//package com.example.bethitracnghiem.controller;
//
//import com.example.bethitracnghiem.entity.Question;
//import com.example.bethitracnghiem.service.QuestionService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api") // Prefix chung
//public class QuestionQueryController { // Class riêng cho việc LẤY câu hỏi
//
//    @Autowired
//    private QuestionService questionService;
//
//    /**
//     * API Lấy 1 câu hỏi (che đáp án đúng)
//     * GET /api/questions/{questionId}
//     */
//    @GetMapping("/questions/{questionId}")
//    @PreAuthorize("isAuthenticated()") // Bất cứ ai đăng nhập đều xem được
//    public ResponseEntity<Question> getQuestionById(@PathVariable Integer questionId) {
//        // TODO: Cần tạo ResponseDTO để che trường "isCorrect" và "correctAnswerText"
//        // Tạm thời trả về Full Entity
//        Question question = questionService.getQuestionById(questionId);
//        return ResponseEntity.ok(question);
//    }
//
//    /**
//     * API Lấy câu hỏi theo Môn học
//     * GET /api/subjects/{subjectId}/questions
//     */
//    @GetMapping("/subjects/{subjectId}/questions")
//    @PreAuthorize("isAuthenticated()")
//    public ResponseEntity<List<Question>> getQuestionsBySubject(@PathVariable Integer subjectId) {
//        // TODO: Che đáp án
//        List<Question> questions = questionService.getQuestionsBySubject(subjectId);
//        return ResponseEntity.ok(questions);
//    }
//
//    /**
//     * API Lấy câu hỏi theo Chương
//     * GET /api/chapters/{chapterId}/questions
//     */
//    @GetMapping("/chapters/{chapterId}/questions")
//    @PreAuthorize("isAuthenticated()")
//    public ResponseEntity<List<Question>> getQuestionsByChapter(@PathVariable Integer chapterId) {
//        // TODO: Che đáp án
//        List<Question> questions = questionService.getQuestionsByChapter(chapterId);
//        return ResponseEntity.ok(questions);
//    }
//
//    /**
//     * API Lấy câu hỏi theo Đoạn văn
//     * GET /api/passages/{passageId}/questions
//     */
//    @GetMapping("/passages/{passageId}/questions")
//    @PreAuthorize("isAuthenticated()")
//    public ResponseEntity<List<Question>> getQuestionsByPassage(@PathVariable Integer passageId) {
//        // TODO: Che đáp án
//        List<Question> questions = questionService.getQuestionsByPassage(passageId);
//        return ResponseEntity.ok(questions);
//    }
//}

package com.example.bethitracnghiem.controller;

import com.example.bethitracnghiem.entity.Question;
import com.example.bethitracnghiem.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")   // prefix chung cho các API câu hỏi dùng để XEM
public class QuestionQueryController {

    @Autowired
    private QuestionService questionService;

    // -------- LẤY 1 CÂU HỎI THEO ID (dùng sau nếu cần) ----------
    @GetMapping("/questions/{questionId}")
    @PreAuthorize("isAuthenticated()")  // chỉ cần đăng nhập là xem được
    public ResponseEntity<Question> getQuestionById(@PathVariable Integer questionId) {
        Question question = questionService.getQuestionById(questionId);
        return ResponseEntity.ok(question);
    }

    // -------- LẤY DANH SÁCH CÂU HỎI THEO MÔN HỌC -------------
    // Chỉ ADMIN và TEACHER mới được xem 10 câu hỏi để quản lý
    @GetMapping("/subjects/{subjectId}/questions")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<List<Question>> getQuestionsBySubject(@PathVariable Integer subjectId) {
        List<Question> questions = questionService.getQuestionsBySubject(subjectId);
        return ResponseEntity.ok(questions);
    }

    // -------- LẤY THEO CHƯƠNG ----------------
    @GetMapping("/chapters/{chapterId}/questions")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<List<Question>> getQuestionsByChapter(@PathVariable Integer chapterId) {
        List<Question> questions = questionService.getQuestionsByChapter(chapterId);
        return ResponseEntity.ok(questions);
    }

    // -------- LẤY THEO ĐOẠN VĂN ----------------
    @GetMapping("/passages/{passageId}/questions")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<List<Question>> getQuestionsByPassage(@PathVariable Integer passageId) {
        List<Question> questions = questionService.getQuestionsByPassage(passageId);
        return ResponseEntity.ok(questions);
    }
}
