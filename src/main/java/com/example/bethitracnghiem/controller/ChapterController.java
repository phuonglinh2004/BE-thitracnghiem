package com.example.bethitracnghiem.controller;

import com.example.bethitracnghiem.dto.ChapterDto;
import com.example.bethitracnghiem.service.ChapterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
// Rất quan trọng: API được lồng trong /api/subjects/{subjectId}
@RequestMapping("/api/subjects/{subjectId}/chapters")
public class ChapterController {

    @Autowired
    private ChapterService chapterService;

    /**
     * API Lấy tất cả chương của 1 môn học (Cho cả Giáo viên và Sinh viên)
     * GET /api/subjects/{subjectId}/chapters
     */
    @GetMapping
    public ResponseEntity<List<ChapterDto>> getChaptersBySubject(@PathVariable Integer subjectId) {
        List<ChapterDto> chapters = chapterService.getChaptersBySubject(subjectId);
        return ResponseEntity.ok(chapters);
    }

    /**
     * API Tạo chương mới cho môn học (Chỉ cho ROLE_TEACHER)
     * POST /api/subjects/{subjectId}/chapters
     */
    @PostMapping
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<ChapterDto> createChapter(@PathVariable Integer subjectId, @Valid @RequestBody ChapterDto chapterDto) {
        ChapterDto createdChapter = chapterService.createChapter(subjectId, chapterDto);

        // Tạo link URI động
        URI location = URI.create(String.format("/api/subjects/%d/chapters/%d", subjectId, createdChapter.getId()));
        return ResponseEntity.created(location).body(createdChapter);
    }

    // --- Các API cho 1 chương cụ thể ---
    // Chúng ta phải tạo một Controller khác hoặc dùng RequestMapping ở mức chi tiết hơn.
    // Tạm thời chúng ta sẽ tạo các API riêng lẻ bên dưới.
}

// Chúng ta nên tạo thêm một Controller nữa để xử lý /api/chapters/{chapterId}
// Nhưng để đơn giản, chúng ta có thể thêm vào đây với một RequestMapping khác

