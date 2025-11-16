package com.example.bethitracnghiem.service;

import com.example.bethitracnghiem.dto.OptionDto; // <-- THÊM DÒNG IMPORT NÀY
import com.example.bethitracnghiem.dto.QuestionRequestDto;
import com.example.bethitracnghiem.entity.*;
import com.example.bethitracnghiem.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private ChapterRepository chapterRepository;
    @Autowired
    private PassageRepository passageRepository;
    @Autowired
    private UserRepository userRepository;

    // --- API TẠO CÂU HỎI MỚI (PHỨC TẠP NHẤT) ---
    @Transactional // Rất quan trọng: Đảm bảo tất cả cùng thành công, hoặc thất bại
    public Question createQuestion(QuestionRequestDto dto, String username) {

        // 1. Tìm người tạo (Giáo viên)
        User currentUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // 2. Tạo đối tượng Question (chưa có options)
        Question question = new Question();
        question.setContent(dto.getContent());
        question.setQuestionType(dto.getQuestionType());
        question.setCreatedBy(currentUser);

        // 3. Xử lý các loại câu hỏi
        if (dto.getQuestionType() == QuestionType.FILL_IN_BLANK) {
            question.setCorrectAnswerText(dto.getCorrectAnswerText());
        }

        // 4. Liên kết câu hỏi với (Môn/Chương/Đoạn văn)
        if (dto.getPassageId() != null) {
            Passage passage = passageRepository.findById(dto.getPassageId())
                    .orElseThrow(() -> new RuntimeException("Passage not found"));
            question.setPassage(passage);
            question.setChapter(passage.getChapter()); // Tự động gán vào chương của đoạn văn
            question.setSubject(passage.getChapter().getSubject()); // Tự động gán vào môn của chương
        } else if (dto.getChapterId() != null) {
            Chapter chapter = chapterRepository.findById(dto.getChapterId())
                    .orElseThrow(() -> new RuntimeException("Chapter not found"));
            question.setChapter(chapter);
            question.setSubject(chapter.getSubject()); // Tự động gán vào môn của chương
        } else if (dto.getSubjectId() != null) {
            Subject subject = subjectRepository.findById(dto.getSubjectId())
                    .orElseThrow(() -> new RuntimeException("Subject not found"));
            question.setSubject(subject);
        } else {
            throw new RuntimeException("Question must belong to a Subject, Chapter, or Passage");
        }

        // 5. Xử lý các lựa chọn (Options)
        List<Option> optionsList = new ArrayList<>();
        // Chỉ tạo options nếu KHÔNG phải là FILL_IN_BLANK và DTO có gửi options
        if (dto.getQuestionType() != QuestionType.FILL_IN_BLANK && dto.getOptions() != null) {

            // --- DÒNG NÀY ĐÃ ĐƯỢC SỬA ---
            for (OptionDto optionDto : dto.getOptions()) { // Không còn "QuestionRequestDto."
                Option option = new Option();
                option.setContent(optionDto.getContent());
                option.setCorrect(optionDto.isCorrect()); // Dùng isCorrect()
                option.setQuestion(question); // Rất quan trọng: Liên kết Option với Question
                optionsList.add(option);
            }
        }

        question.setOptions(optionsList); // Gán danh sách options vào Question

        // 6. Lưu Question (và Options sẽ tự động được lưu theo nhờ CascadeType.ALL)
        return questionRepository.save(question);
    }

    // --- CÁC API LẤY CÂU HỎI ---

    // Lấy câu hỏi theo Môn học
    @Transactional(readOnly = true)
    public List<Question> getQuestionsBySubject(Integer subjectId) {
        return questionRepository.findBySubjectId(subjectId);
    }

    // Lấy câu hỏi theo Chương
    @Transactional(readOnly = true)
    public List<Question> getQuestionsByChapter(Integer chapterId) {
        return questionRepository.findByChapterId(chapterId);
    }

    // Lấy câu hỏi theo Đoạn văn
    @Transactional(readOnly = true)
    public List<Question> getQuestionsByPassage(Integer passageId) {
        return questionRepository.findByPassageId(passageId);
    }

    // Lấy 1 câu hỏi
    @Transactional(readOnly = true)
    public Question getQuestionById(Integer questionId) {
        return questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));
    }

    // Xóa câu hỏi
    @Transactional
    public void deleteQuestion(Integer questionId) {
        questionRepository.deleteById(questionId);
    }

    // (Lưu ý: Chúng ta sẽ làm DTO trả về (ResponseDTO) sau để che đáp án đúng
    // Hiện tại, chúng ta cứ trả về Entity Question đầy đủ để kiểm tra)
}