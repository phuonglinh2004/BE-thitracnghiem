package com.example.bethitracnghiem.controller;

import com.example.bethitracnghiem.dto.PassageDto;
import com.example.bethitracnghiem.service.PassageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
// API được lồng trong /api/chapters/{chapterId}
@RequestMapping("/api/chapters/{chapterId}/passages")
public class PassageController {

    @Autowired
    private PassageService passageService;

    /**
     * API Lấy tất cả đoạn văn của 1 chương (Cho cả Giáo viên và Sinh viên)
     * GET /api/chapters/{chapterId}/passages
     */
    @GetMapping
    public ResponseEntity<List<PassageDto>> getPassagesByChapter(@PathVariable Integer chapterId) {
        List<PassageDto> passages = passageService.getPassagesByChapter(chapterId);
        return ResponseEntity.ok(passages);
    }

    /**
     * API Tạo đoạn văn mới cho chương (Chỉ cho ROLE_TEACHER)
     * POST /api/chapters/{chapterId}/passages
     */
    @PostMapping
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<PassageDto> createPassage(@PathVariable Integer chapterId, @Valid @RequestBody PassageDto passageDto) {
        PassageDto createdPassage = passageService.createPassage(chapterId, passageDto);

        URI location = URI.create(String.format("/api/passages/%d", createdPassage.getId()));
        return ResponseEntity.created(location).body(createdPassage);
    }
}

