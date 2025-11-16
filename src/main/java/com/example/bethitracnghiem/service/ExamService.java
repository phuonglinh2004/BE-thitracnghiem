//package com.example.bethitracnghiem.service;
//
//import com.example.bethitracnghiem.dto.ExamQuestionDto;
//import com.example.bethitracnghiem.dto.ExamRequestDto;
//import com.example.bethitracnghiem.entity.*;
//import com.example.bethitracnghiem.repository.*;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.math.BigDecimal;
//import java.util.List;
//
//@Service
//public class ExamService {
//
//    @Autowired
//    private ExamRepository examRepository;
//
//    @Autowired
//    private ExamQuestionRepository examQuestionRepository;
//
//    @Autowired
//    private SubjectRepository subjectRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private QuestionRepository questionRepository;
//
//    // --- Logic cho Giáo viên ---
//
//    /**
//     * Tạo một "vỏ" đề thi mới (chưa có câu hỏi)
//     */
//    @Transactional
//    public Exam createExam(ExamRequestDto dto, String username) {
//        User creator = userRepository.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
//
//        Subject subject = subjectRepository.findById(dto.getSubjectId())
//                .orElseThrow(() -> new RuntimeException("Subject not found"));
//
//        Exam exam = new Exam();
//        exam.setTitle(dto.getTitle());
//        exam.setDurationMinutes(dto.getDurationMinutes());
//        exam.setCreator(creator);
//        exam.setSubject(subject);
//        exam.setActive(dto.isActive());
//
//        return examRepository.save(exam);
//    }
//
//    /**
//     * Thêm một câu hỏi từ Ngân hàng câu hỏi vào Đề thi
//     */
//    public ExamQuestion addQuestionToExam(Integer examId, ExamQuestionDto dto) {
//        Exam exam = examRepository.findById(examId)
//                .orElseThrow(() -> new RuntimeException("Exam not found"));
//
//        Question question = questionRepository.findById(dto.getQuestionId())
//                .orElseThrow(() -> new RuntimeException("Question not found"));
//
//        ExamQuestion examQuestion = new ExamQuestion();
//        examQuestion.setExam(exam);
//        examQuestion.setQuestion(question);
//
//        // Set điểm, nếu có gửi lên thì lấy, không thì lấy điểm mặc định (1.0)
//        if (dto.getPoints() != null) {
//            examQuestion.setPoints(dto.getPoints());
//        }
//        // Nếu không set, nó sẽ tự lấy giá trị default (1.0) từ Entity
//
//        return examQuestionRepository.save(examQuestion);
//    }
//
//    // (Chúng ta sẽ làm logic Xóa câu hỏi khỏi đề thi sau)
//
//    // --- Logic cho Sinh viên/Giáo viên ---
//
//    /**
//     * Lấy tất cả các đề thi (chung)
//     */
//    public List<Exam> getAllExams() {
//        return examRepository.findAll();
//    }
//
//    /**
//     * Lấy tất cả đề thi của MỘT MÔN HỌC
//     */
//    public List<Exam> getExamsBySubject(Integer subjectId) {
//        return examRepository.findBySubjectId(subjectId);
//    }
//
//    /**
//     * Lấy chi tiết một đề thi (bao gồm danh sách câu hỏi của nó)
//     */
//    public Exam getExamDetails(Integer examId) {
//        Exam exam = examRepository.findById(examId)
//                .orElseThrow(() -> new RuntimeException("Exam not found"));
//
//        // Load danh sách câu hỏi (do đang set là LAZY)
//        exam.getExamQuestions().size();
//
//        return exam;
//    }
//
//    public Exam toggleExamStatus(Integer examId) {
//        Exam exam = getExamDetails(examId);
//        exam.setActive(!exam.isActive());
//        return examRepository.save(exam);
//    }
//
//}

package com.example.bethitracnghiem.service;

import com.example.bethitracnghiem.dto.ExamQuestionDto;
import com.example.bethitracnghiem.dto.ExamRequestDto;
import com.example.bethitracnghiem.entity.*;
import com.example.bethitracnghiem.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private ExamQuestionRepository examQuestionRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private QuestionRepository questionRepository;

    // --- Logic cho Giáo viên ---

    /**
     * Tạo một "vỏ" đề thi mới (chưa có câu hỏi)
     */
    @Transactional
    public Exam createExam(ExamRequestDto dto, String username) {
        User creator = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        Exam exam = new Exam();
        exam.setTitle(dto.getTitle());
        exam.setDurationMinutes(dto.getDurationMinutes());
        exam.setCreator(creator);
        exam.setSubject(subject);
        exam.setActive(dto.isActive());

        return examRepository.save(exam);
    }

    /**
     * Thêm một câu hỏi từ Ngân hàng câu hỏi vào Đề thi
     */
    public ExamQuestion addQuestionToExam(Integer examId, ExamQuestionDto dto) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        Question question = questionRepository.findById(dto.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found"));

        ExamQuestion examQuestion = new ExamQuestion();
        examQuestion.setExam(exam);
        examQuestion.setQuestion(question);

        // Set điểm, nếu có gửi lên thì lấy, không thì lấy điểm mặc định (1.0)
        if (dto.getPoints() != null) {
            examQuestion.setPoints(dto.getPoints());
        }
        // Nếu không set, nó sẽ tự lấy giá trị default (1.0) từ Entity

        return examQuestionRepository.save(examQuestion);
    }

    // --- Logic cho Sinh viên/Giáo viên ---

    /**
     * Lấy tất cả các đề thi (chung)
     */
    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    /**
     * Lấy tất cả đề thi của MỘT MÔN HỌC
     */
    public List<Exam> getExamsBySubject(Integer subjectId) {
        return examRepository.findBySubjectId(subjectId);
    }

    /**
     * Lấy chi tiết một đề thi (bao gồm danh sách câu hỏi của nó)
     */
    public Exam getExamDetails(Integer examId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        // Load danh sách câu hỏi (do đang set là LAZY)
        exam.getExamQuestions().size();

        return exam;
    }

    /**
     * Bật / Tắt trạng thái Đề thi (Mở/Đóng)
     */
    @Transactional // <-- Thêm cái này để đảm bảo lưu xuống DB an toàn
    public Exam toggleExamStatus(Integer examId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        exam.setActive(!exam.isActive()); // Đảo ngược trạng thái
        return examRepository.save(exam);
    }

}