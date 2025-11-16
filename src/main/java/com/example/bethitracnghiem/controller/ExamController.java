//package com.example.bethitracnghiem.controller;
//
//import com.example.bethitracnghiem.dto.ExamQuestionDto;
//import com.example.bethitracnghiem.dto.ExamRequestDto;
//import com.example.bethitracnghiem.entity.Exam;
//import com.example.bethitracnghiem.entity.ExamQuestion;
//import com.example.bethitracnghiem.service.ExamService;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.core.Authentication;
//import org.springframework.web.bind.annotation.*;
//
//import java.net.URI;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/exams")
//public class ExamController {
//
//    @Autowired
//    private ExamService examService;
//
//    // --- API CHO GIÁO VIÊN ---
//
//    /**
//     * API Tạo một "vỏ" đề thi mới
//     * POST /api/exams
//     */
//    @PostMapping
//    @PreAuthorize("hasRole('TEACHER')")
//    public ResponseEntity<Exam> createExam(@Valid @RequestBody ExamRequestDto examDto, Authentication authentication) {
//        String username = authentication.getName();
//        Exam createdExam = examService.createExam(examDto, username);
//        return ResponseEntity.created(URI.create("/api/exams/" + createdExam.getId())).body(createdExam);
//    }
//
//    /**
//     * API Thêm 1 câu hỏi vào đề thi
//     * POST /api/exams/{examId}/questions
//     */
//    @PostMapping("/{examId}/questions")
//    @PreAuthorize("hasRole('TEACHER')")
//    public ResponseEntity<ExamQuestion> addQuestionToExam(@PathVariable Integer examId, @Valid @RequestBody ExamQuestionDto examQuestionDto) {
//        ExamQuestion examQuestion = examService.addQuestionToExam(examId, examQuestionDto);
//        return ResponseEntity.ok(examQuestion);
//    }
//
//    // --- API CHUNG (CHO CẢ SINH VIÊN VÀ GIÁO VIÊN) ---
//
//    /**
//     * API Lấy tất cả đề thi
//     * GET /api/exams
//     */
//    @GetMapping
//    @PreAuthorize("isAuthenticated()") // Bất cứ ai đăng nhập đều xem được
//    public ResponseEntity<List<Exam>> getAllExams() {
//        List<Exam> exams = examService.getAllExams();
//        return ResponseEntity.ok(exams);
//    }
//
//    /**
//     * API Lấy tất cả đề thi CỦA MỘT MÔN HỌC
//     * GET /api/subjects/{subjectId}/exams
//     */
//    @GetMapping("/by-subject/{subjectId}") // Đổi đường dẫn để tránh trùng lặp
//    @PreAuthorize("isAuthenticated()")
//    public ResponseEntity<List<Exam>> getExamsBySubject(@PathVariable Integer subjectId) {
//        List<Exam> exams = examService.getExamsBySubject(subjectId);
//        return ResponseEntity.ok(exams);
//    }
//
//
//    /**
//     * API Lấy chi tiết 1 đề thi (bao gồm danh sách câu hỏi)
//     * GET /api/exams/{examId}
//     */
//    @GetMapping("/{examId}")
//    @PreAuthorize("isAuthenticated()")
//    public ResponseEntity<Exam> getExamDetails(@PathVariable Integer examId) {
//        // TODO: Cần tạo DTO để che đáp án đúng của các câu hỏi
//        Exam exam = examService.getExamDetails(examId);
//        return ResponseEntity.ok(exam);
//    }
//    @PatchMapping("/{examId}/toggle")
//    @PreAuthorize("hasRole('TEACHER')")
//    public ResponseEntity<?> toggleExamStatus(@PathVariable Integer examId) {
//        Exam updatedExam = examService.toggleExamStatus(examId);
//        return ResponseEntity.ok(updatedExam);
//    }
//
//}

package com.example.bethitracnghiem.controller;

import com.example.bethitracnghiem.dto.ExamQuestionDto;
import com.example.bethitracnghiem.dto.ExamRequestDto;
import com.example.bethitracnghiem.entity.Exam;
import com.example.bethitracnghiem.entity.ExamQuestion;
import com.example.bethitracnghiem.service.ExamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/exams")
public class ExamController {

    @Autowired
    private ExamService examService;

    // --- API CHO GIÁO VIÊN ---

    /**
     * API Tạo một "vỏ" đề thi mới
     * POST /api/exams
     */
    @PostMapping
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<Exam> createExam(@Valid @RequestBody ExamRequestDto examDto, Authentication authentication) {
        String username = authentication.getName();
        Exam createdExam = examService.createExam(examDto, username);
        return ResponseEntity.created(URI.create("/api/exams/" + createdExam.getId())).body(createdExam);
    }

    /**
     * API Thêm 1 câu hỏi vào đề thi
     * POST /api/exams/{examId}/questions
     */
    @PostMapping("/{examId}/questions")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<ExamQuestion> addQuestionToExam(@PathVariable Integer examId, @Valid @RequestBody ExamQuestionDto examQuestionDto) {
        ExamQuestion examQuestion = examService.addQuestionToExam(examId, examQuestionDto);
        return ResponseEntity.ok(examQuestion);
    }

    /**
     * API Bật / Tắt (Mở / Đóng) đề thi
     * POST /api/exams/toggle/{examId}
     */
    @PostMapping("/toggle/{examId}") // <-- SỬA THÀNH POST và ĐÚNG URL
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<Exam> toggleExamStatus(@PathVariable Integer examId) {
        Exam updatedExam = examService.toggleExamStatus(examId);
        return ResponseEntity.ok(updatedExam);
    }

    // --- API CHUNG (CHO CẢ SINH VIÊN VÀ GIÁO VIÊN) ---

    /**
     * API Lấy tất cả đề thi
     * GET /api/exams
     */
    @GetMapping
    @PreAuthorize("isAuthenticated()") // Bất cứ ai đăng nhập đều xem được
    public ResponseEntity<List<Exam>> getAllExams() {
        List<Exam> exams = examService.getAllExams();
        return ResponseEntity.ok(exams);
    }

    /**
     * API Lấy tất cả đề thi CỦA MỘT MÔN HỌC
     * GET /api/subjects/{subjectId}/exams
     */
    @GetMapping("/by-subject/{subjectId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<Exam>> getExamsBySubject(@PathVariable Integer subjectId) {
        List<Exam> exams = examService.getExamsBySubject(subjectId);
        return ResponseEntity.ok(exams);
    }

    /**
     * API Lấy chi tiết 1 đề thi (bao gồm danh sách câu hỏi)
     * GET /api/exams/{examId}
     */
    @GetMapping("/{examId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Exam> getExamDetails(@PathVariable Integer examId) {
        // TODO: Cần tạo DTO để che đáp án đúng của các câu hỏi
        Exam exam = examService.getExamDetails(examId);
        return ResponseEntity.ok(exam);
    }
}