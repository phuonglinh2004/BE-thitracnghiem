package com.example.bethitracnghiem.controller;

import com.example.bethitracnghiem.dto.ExamSubmissionDto;
import com.example.bethitracnghiem.entity.ExamResult;
import com.example.bethitracnghiem.entity.ExamSession;
import com.example.bethitracnghiem.service.ExamService;
import com.example.bethitracnghiem.service.ExamSessionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map; // <-- THÊM DÒNG IMPORT NÀY

@RestController
@RequestMapping("/api/sessions")
@PreAuthorize("hasRole('STUDENT')") // Chỉ Sinh viên mới được thi
public class ExamSessionController {

    @Autowired
    private ExamSessionService examSessionService;

    @Autowired
    private ExamService examService; // Dùng lại service cũ để lấy đề

    /**
     * API 1: Sinh viên BẮT ĐẦU làm bài
     * POST /api/sessions/start
     * * Client chỉ cần gửi { "examId": 123 }
     */
    @PostMapping("/start")
    public ResponseEntity<?> startExam(@RequestBody java.util.Map<String, Integer> payload, Authentication authentication) {
        String username = authentication.getName();
        Integer examId = payload.get("examId");

        if (examId == null) {
            return ResponseEntity.badRequest().body("Missing examId");
        }

        ExamSession session = examSessionService.startExam(examId, username);

        // TODO: Trả về DTO che đáp án đúng
        // Tạm thời trả về 1 session và đề thi đầy đủ
        return ResponseEntity.ok(Map.of( // <-- Dòng này giờ sẽ hết lỗi
                "session", session,
                "examDetails", examService.getExamDetails(examId)
        ));
    }

    /**
     * API 3 (MỚI): Lấy chi tiết phiên thi (khi F5/refresh)
     * GET /api/sessions/{sessionId}
     */
    @GetMapping("/{sessionId}")
    public ResponseEntity<?> getSessionDetails(@PathVariable Integer sessionId, Authentication authentication) {
        String username = authentication.getName();
        ExamSession session = examSessionService.getSessionDetails(sessionId, username);

        // Trả về y hệt như API /start [cite: 323-324]
        return ResponseEntity.ok(Map.of(
                "session", session,
                "examDetails", session.getExam() // Lấy đề thi từ session
        ));
    }
    /**
     * API 2: Sinh viên NỘP BÀI
     * POST /api/sessions/{sessionId}/submit
     * * Client gửi một danh sách các câu trả lời
     */
    @PostMapping("/{sessionId}/submit")
    public ResponseEntity<ExamResult> submitExam(@PathVariable Integer sessionId,
                                                 @Valid @RequestBody ExamSubmissionDto submissionDto,
                                                 Authentication authentication) {
        String username = authentication.getName();
        ExamResult result = examSessionService.submitExam(sessionId, submissionDto, username);

        // Trả về kết quả (điểm số)
        return ResponseEntity.ok(result);
    }
}