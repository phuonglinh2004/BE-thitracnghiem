package com.example.bethitracnghiem.controller;

import com.example.bethitracnghiem.dto.QuestionRequestDto;
import com.example.bethitracnghiem.entity.Question;
import com.example.bethitracnghiem.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/questions")
@PreAuthorize("hasRole('TEACHER')") // Chỉ Giáo viên mới được thao tác
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    /**
     * API Tạo câu hỏi mới (Bao gồm cả Options)
     * POST /api/questions
     */
    @PostMapping
    public ResponseEntity<Question> createQuestion(@Valid @RequestBody QuestionRequestDto questionDto, Authentication authentication) {
        String username = authentication.getName();
        Question createdQuestion = questionService.createQuestion(questionDto, username);

        // Trả về Entity đầy đủ (bao gồm cả đáp án) vì đây là API của Giáo viên
        return ResponseEntity.created(URI.create("/api/questions/" + createdQuestion.getId())).body(createdQuestion);
    }

    /**
     * API Xóa 1 câu hỏi
     * DELETE /api/questions/{questionId}
     */
    @DeleteMapping("/{questionId}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Integer questionId) {
        questionService.deleteQuestion(questionId);
        return ResponseEntity.noContent().build();
    }

    // (API Cập nhật (PUT) sẽ phức tạp, chúng ta sẽ làm sau nếu cần)
}