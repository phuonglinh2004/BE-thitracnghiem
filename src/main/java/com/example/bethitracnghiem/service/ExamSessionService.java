//package com.example.bethitracnghiem.service;
//
//import com.example.bethitracnghiem.dto.ExamSubmissionDto;
//import com.example.bethitracnghiem.dto.StudentAnswerDto;
//import com.example.bethitracnghiem.entity.*;
//import com.example.bethitracnghiem.repository.*;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.*;
//import java.util.stream.Collectors;
//
//@Service
//public class ExamSessionService {
//
//    @Autowired
//    private ExamSessionRepository examSessionRepository;
//    @Autowired
//    private ExamResultRepository examResultRepository;
//    @Autowired
//    private StudentAnswerRepository studentAnswerRepository;
//    @Autowired
//    private ExamRepository examRepository;
//    @Autowired
//    private UserRepository userRepository;
//
//    /**
//     * API 1: Bắt đầu một phiên thi
//     */
//    @Transactional
//    public ExamSession startExam(Integer examId, String username) {
//        User student = userRepository.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
//
//        Exam exam = examRepository.findById(examId)
//                .orElseThrow(() -> new RuntimeException("Exam not found"));
//
//        // TODO: Kiểm tra xem sinh viên này đã thi đề này chưa
//        // TODO: Kiểm tra xem đề thi này có "isActive" không
//
//        ExamSession session = new ExamSession();
//        session.setStudent(student);
//        session.setExam(exam);
//        session.setStartTime(LocalDateTime.now());
//        session.setStatus(ExamStatus.IN_PROGRESS);
//
//        return examSessionRepository.save(session);
//    }
//
//
//    /**
//     * API 2: Nộp bài và Chấm điểm
//     */
//    @Transactional
//    public ExamResult submitExam(Integer sessionId, ExamSubmissionDto submissionDto, String username) {
//        // 1. Lấy phiên thi (session)
//        ExamSession session = examSessionRepository.findById(sessionId)
//                .orElseThrow(() -> new RuntimeException("Exam session not found"));
//
//        // 2. Xác thực: Người nộp bài có phải là người bắt đầu session không
//        if (!session.getStudent().getUsername().equals(username)) {
//            throw new RuntimeException("Unauthorized submission");
//        }
//
//        // 3. Kiểm tra: Session có đang thi không
//        if (session.getStatus() != ExamStatus.IN_PROGRESS) {
//            throw new RuntimeException("Exam session is not in progress");
//        }
//
//        // 4. Lấy đề thi gốc (để lấy đáp án đúng)
//        Exam exam = session.getExam();
//        // Lấy tất cả câu hỏi + điểm của đề thi gốc
//        Map<Integer, ExamQuestion> correctAnswersMap = exam.getExamQuestions().stream()
//                .collect(Collectors.toMap(eq -> eq.getQuestion().getId(), eq -> eq));
//
//        int correctCount = 0;
//        BigDecimal totalScore = BigDecimal.ZERO;
//        List<StudentAnswer> studentAnswers = new ArrayList<>();
//
//        // 5. Lặp qua từng câu trả lời của sinh viên để CHẤM ĐIỂM
//        for (StudentAnswerDto answerDto : submissionDto.getAnswers()) {
//            StudentAnswer sa = new StudentAnswer();
//            sa.setExamSession(session);
//
//            Integer qId = answerDto.getQuestionId();
//            ExamQuestion examQuestion = correctAnswersMap.get(qId);
//
//            if (examQuestion == null) continue; // Bỏ qua nếu câu hỏi không có trong đề
//
//            Question question = examQuestion.getQuestion();
//            sa.setQuestion(question);
//
//            boolean isCorrect = false;
//
//            // Chấm điểm
//            switch (question.getQuestionType()) {
//                case SINGLE_CHOICE:
//                case MULTIPLE_CHOICE:
//                    sa.setSelectedOptionIds(answerDto.getSelectedOptionIds());
//                    isCorrect = checkChoiceAnswer(question, answerDto.getSelectedOptionIds());
//                    break;
//                case FILL_IN_BLANK:
//                    sa.setAnswerText(answerDto.getAnswerText());
//                    isCorrect = checkFillInBlankAnswer(question, answerDto.getAnswerText());
//                    break;
//            }
//
//            // 6. Ghi nhận kết quả cho câu trả lời này
//            // --- SỬA LỖI Ở ĐÂY ---
//            sa.setIsCorrect(isCorrect); // Đổi từ setCorrect thành setIsCorrect
//            // --- HẾT SỬA LỖI ---
//
//            if (isCorrect) {
//                sa.setPointsEarned(examQuestion.getPoints()); // Lấy điểm từ đề thi
//                totalScore = totalScore.add(examQuestion.getPoints());
//                correctCount++;
//            } else {
//                sa.setPointsEarned(BigDecimal.ZERO);
//            }
//
//            studentAnswers.add(sa);
//        }
//
//        // 7. Lưu tất cả câu trả lời của sinh viên vào DB
//        studentAnswerRepository.saveAll(studentAnswers);
//
//        // 8. Cập nhật trạng thái phiên thi
//        session.setEndTime(LocalDateTime.now());
//        session.setStatus(ExamStatus.COMPLETED);
//        examSessionRepository.save(session);
//
//        // 9. Tạo và lưu kết quả tổng kết
//        ExamResult result = new ExamResult();
//        result.setExamSession(session);
//        result.setStudent(session.getStudent());
//        result.setExam(session.getExam());
//        result.setTotalScore(totalScore);
//        result.setTotalQuestions(exam.getExamQuestions().size());
//        result.setCorrectAnswers(correctCount);
//        result.setCompletedAt(session.getEndTime());
//
//        return examResultRepository.save(result);
//    }
//
//    // --- Hàm riêng tư (private) để chấm điểm ---
//
//    private boolean checkChoiceAnswer(Question question, String selectedOptionIds) {
//        if (selectedOptionIds == null || selectedOptionIds.isEmpty()) {
//            return false;
//        }
//
//        // 1. Lấy TẤT CẢ đáp án ĐÚNG từ câu hỏi gốc
//        Set<String> correctIds = question.getOptions().stream()
//                .filter(Option::isCorrect)
//                .map(option -> option.getId().toString())
//                .collect(Collectors.toSet());
//
//        // 2. Lấy TẤT CẢ đáp án của SINH VIÊN
//        Set<String> studentIds = Arrays.stream(selectedOptionIds.split(","))
//                .collect(Collectors.toSet());
//
//        // 3. So sánh (phải giống hệt nhau)
//        return correctIds.equals(studentIds);
//    }
//
//    private boolean checkFillInBlankAnswer(Question question, String answerText) {
//        if (answerText == null || answerText.trim().isEmpty()) {
//            return false;
//        }
//        // So sánh (không phân biệt hoa thường, xóa khoảng trắng)
//        return question.getCorrectAnswerText().trim().equalsIgnoreCase(answerText.trim());
//    }
//    /**
//     * API 3 (MỚI): Lấy chi tiết phiên thi (dùng khi SV F5/refresh trang)
//     */
//    @Transactional(readOnly = true) // readOnly = true vì chỉ đọc, không sửa
//    public ExamSession getSessionDetails(Integer sessionId, String username) {
//        // 1. Lấy phiên thi
//        ExamSession session = examSessionRepository.findById(sessionId)
//                .orElseThrow(() -> new RuntimeException("Exam session not found"));
//
//        // 2. Xác thực: Người xem có phải là người thi không
//        if (!session.getStudent().getUsername().equals(username)) {
//            throw new RuntimeException("Unauthorized: You do not own this session");
//        }
//
//        // 3. (Rất quan trọng) Tải (load) đề thi và câu hỏi (do LAZY loading)
//        // Chúng ta cần "chạm" vào để Hibernate tải dữ liệu
//        Exam exam = session.getExam();
//        exam.getExamQuestions().size(); // Chạm vào danh sách câu hỏi của đề
//
//        // (Chúng ta sẽ che đáp án ở Frontend, Backend cứ trả về)
//
//        return session;
//    }
//}

package com.example.bethitracnghiem.service;

import com.example.bethitracnghiem.dto.ExamSubmissionDto;
import com.example.bethitracnghiem.dto.StudentAnswerDto;
import com.example.bethitracnghiem.entity.*;
import com.example.bethitracnghiem.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ExamSessionService {

    @Autowired
    private ExamSessionRepository examSessionRepository;
    @Autowired
    private ExamResultRepository examResultRepository;
    @Autowired
    private StudentAnswerRepository studentAnswerRepository;
    @Autowired
    private ExamRepository examRepository;
    @Autowired
    private UserRepository userRepository;

    /**
     * API 1: Bắt đầu một phiên thi
     */
    @Transactional
    public ExamSession startExam(Integer examId, String username) {
        User student = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        if (!exam.isActive()) {
            throw new RuntimeException("Exam is not active");
        }

        ExamSession session = new ExamSession();
        session.setStudent(student);
        session.setExam(exam);
        session.setStartTime(LocalDateTime.now());
        session.setStatus(ExamStatus.IN_PROGRESS);

        return examSessionRepository.save(session);
    }

    /**
     * API 2: Nộp bài và Chấm điểm
     */
    @Transactional
    public ExamResult submitExam(Integer sessionId, ExamSubmissionDto submissionDto, String username) {
        // 1. Lấy phiên thi (session)
        ExamSession session = examSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Exam session not found"));

        // 2. Xác thực
        if (!session.getStudent().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized submission");
        }

        // 3. Kiểm tra trạng thái
        if (session.getStatus() != ExamStatus.IN_PROGRESS) {
            throw new RuntimeException("Exam session is not in progress");
        }

        // 4. Lấy đề thi gốc và TẢI DỮ LIỆU (SỬA LỖI TẠI ĐÂY)
        // Chúng ta phải "chạm" vào options để Hibernate tải nó lên trước khi kết nối đóng
        Exam exam = session.getExam();
        Map<Integer, ExamQuestion> correctAnswersMap = new HashMap<>();

        for (ExamQuestion eq : exam.getExamQuestions()) {
            Question q = eq.getQuestion();
            // QUAN TRỌNG: Gọi .size() để ép Hibernate tải danh sách Options
            q.getOptions().size();
            correctAnswersMap.put(q.getId(), eq);
        }

        int correctCount = 0;
        BigDecimal totalScore = BigDecimal.ZERO;
        List<StudentAnswer> studentAnswers = new ArrayList<>();

        // 5. Chấm điểm
        for (StudentAnswerDto answerDto : submissionDto.getAnswers()) {
            StudentAnswer sa = new StudentAnswer();
            sa.setExamSession(session);

            Integer qId = answerDto.getQuestionId();
            ExamQuestion examQuestion = correctAnswersMap.get(qId);

            if (examQuestion == null) continue;

            Question question = examQuestion.getQuestion();
            sa.setQuestion(question);

            boolean isCorrect = false;

            switch (question.getQuestionType()) {
                case SINGLE_CHOICE:
                case MULTIPLE_CHOICE:
                    sa.setSelectedOptionIds(answerDto.getSelectedOptionIds());
                    isCorrect = checkChoiceAnswer(question, answerDto.getSelectedOptionIds());
                    break;
                case FILL_IN_BLANK:
                    sa.setAnswerText(answerDto.getAnswerText());
                    isCorrect = checkFillInBlankAnswer(question, answerDto.getAnswerText());
                    break;
            }

            // Lưu kết quả
            sa.setIsCorrect(isCorrect);

            if (isCorrect) {
                sa.setPointsEarned(examQuestion.getPoints());
                totalScore = totalScore.add(examQuestion.getPoints());
                correctCount++;
            } else {
                sa.setPointsEarned(BigDecimal.ZERO);
            }

            studentAnswers.add(sa);
        }

        // 7. Lưu vào DB
        studentAnswerRepository.saveAll(studentAnswers);

        // 8. Cập nhật trạng thái phiên thi
        session.setEndTime(LocalDateTime.now());
        session.setStatus(ExamStatus.COMPLETED);
        examSessionRepository.save(session);

        // 9. Tạo kết quả
        ExamResult result = new ExamResult();
        result.setExamSession(session);
        result.setStudent(session.getStudent());
        result.setExam(session.getExam());
        result.setTotalScore(totalScore);
        result.setTotalQuestions(exam.getExamQuestions().size());
        result.setCorrectAnswers(correctCount);
        result.setCompletedAt(session.getEndTime());

        return examResultRepository.save(result);
    }

    // --- Hàm phụ trợ ---

    private boolean checkChoiceAnswer(Question question, String selectedOptionIds) {
        if (selectedOptionIds == null || selectedOptionIds.isEmpty()) {
            return false;
        }

        // Lấy đáp án đúng (Dữ liệu đã được tải ở trên nên không bị lỗi nữa)
        Set<String> correctIds = question.getOptions().stream()
                .filter(Option::isCorrect)
                .map(option -> option.getId().toString())
                .collect(Collectors.toSet());

        Set<String> studentIds = Arrays.stream(selectedOptionIds.split(","))
                .filter(s -> !s.trim().isEmpty())
                .collect(Collectors.toSet());

        return correctIds.equals(studentIds);
    }

    private boolean checkFillInBlankAnswer(Question question, String answerText) {
        if (answerText == null || answerText.trim().isEmpty()) {
            return false;
        }
        String correctAnswer = question.getCorrectAnswerText();
        return correctAnswer != null && correctAnswer.trim().equalsIgnoreCase(answerText.trim());
    }

    /**
     * API 3: Lấy chi tiết phiên thi (dùng khi F5)
     */
    @Transactional(readOnly = true)
    public ExamSession getSessionDetails(Integer sessionId, String username) {
        ExamSession session = examSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Exam session not found"));

        if (!session.getStudent().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized: You do not own this session");
        }

        // Tải dữ liệu trước khi trả về
        Exam exam = session.getExam();
        for (ExamQuestion eq : exam.getExamQuestions()) {
            eq.getQuestion().getOptions().size();
        }

        return session;
    }
}