package com.example.bethitracnghiem.controller;

import com.example.bethitracnghiem.dto.PassageDto;
import com.example.bethitracnghiem.service.PassageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/passages") // Prefix API riêng cho các thao tác trên 1 đoạn văn
public class PassageDetailController {

    @Autowired
    private PassageService passageService;

    /**
     * API Lấy 1 đoạn văn cụ thể (Cho cả Giáo viên và Sinh viên)
     * GET /api/passages/{passageId}
     */
    @GetMapping("/{passageId}")
    public ResponseEntity<PassageDto> getPassageById(@PathVariable Integer passageId) {
        PassageDto passage = passageService.getPassageById(passageId);
        return ResponseEntity.ok(passage);
    }

    /**
     * API Cập nhật 1 đoạn văn (Chỉ cho ROLE_TEACHER)
     * PUT /api/passages/{passageId}
     */
    @PutMapping("/{passageId}")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<PassageDto> updatePassage(@PathVariable Integer passageId, @Valid @RequestBody PassageDto passageDto) {
        PassageDto updatedPassage = passageService.updatePassage(passageId, passageDto);
        return ResponseEntity.ok(updatedPassage);
    }

    /**
     * API Xóa 1 đoạn văn (Chỉ cho ROLE_TEACHER)
     * DELETE /api/passages/{passageId}
     */
    @DeleteMapping("/{passageId}")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<Void> deletePassage(@PathVariable Integer passageId) {
        passageService.deletePassage(passageId);
        return ResponseEntity.noContent().build();
    }
}