package com.example.bethitracnghiem.controller;

import com.example.bethitracnghiem.dto.ChapterDto;
import com.example.bethitracnghiem.service.ChapterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chapters") // Một prefix API riêng cho các thao tác trên 1 chương
public class ChapterDetailController { // Tên class khác

    @Autowired
    private ChapterService chapterService;

    /**
     * API Lấy 1 chương cụ thể (Cho cả Giáo viên và Sinh viên)
     * GET /api/chapters/{chapterId}
     */
    @GetMapping("/{chapterId}")
    public ResponseEntity<ChapterDto> getChapterById(@PathVariable Integer chapterId) {
        ChapterDto chapter = chapterService.getChapterById(chapterId);
        return ResponseEntity.ok(chapter);
    }

    /**
     * API Cập nhật 1 chương (Chỉ cho ROLE_TEACHER)
     * PUT /api/chapters/{chapterId}
     */
    @PutMapping("/{chapterId}")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<ChapterDto> updateChapter(@PathVariable Integer chapterId, @Valid @RequestBody ChapterDto chapterDto) {
        ChapterDto updatedChapter = chapterService.updateChapter(chapterId, chapterDto);
        return ResponseEntity.ok(updatedChapter);
    }

    /**
     * API Xóa 1 chương (Chỉ cho ROLE_TEACHER)
     * DELETE /api/chapters/{chapterId}
     */
    @DeleteMapping("/{chapterId}")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<Void> deleteChapter(@PathVariable Integer chapterId) {
        chapterService.deleteChapter(chapterId);
        return ResponseEntity.noContent().build();
    }
}
