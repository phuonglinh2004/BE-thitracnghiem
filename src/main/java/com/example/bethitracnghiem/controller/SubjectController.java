package com.example.bethitracnghiem.controller;

import com.example.bethitracnghiem.dto.SubjectDto;
import com.example.bethitracnghiem.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    /**
     * API Lấy tất cả môn học (Cho cả Giáo viên và Sinh viên)
     * GET /api/subjects
     */
    @GetMapping
    public ResponseEntity<List<SubjectDto>> getAllSubjects() {
        List<SubjectDto> subjects = subjectService.getAllSubjects();
        return ResponseEntity.ok(subjects);
    }

    /**
     * API Lấy chi tiết 1 môn học (Cho cả Giáo viên và Sinh viên)
     * GET /api/subjects/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<SubjectDto> getSubjectById(@PathVariable Integer id) {
        SubjectDto subject = subjectService.getSubjectById(id);
        return ResponseEntity.ok(subject);
    }

    /**
     * API Tạo môn học mới (Chỉ cho ROLE_TEACHER)
     * POST /api/subjects
     */
    @PostMapping
    @PreAuthorize("hasRole('TEACHER')") // Chỉ giáo viên mới được tạo
    public ResponseEntity<SubjectDto> createSubject(@Valid @RequestBody SubjectDto subjectDto, Authentication authentication) {
        // Lấy username của giáo viên đang đăng nhập từ token
        String username = authentication.getName();
        SubjectDto createdSubject = subjectService.createSubject(subjectDto, username);

        // Trả về 201 Created và link tới tài nguyên mới
        return ResponseEntity.created(URI.create("/api/subjects/" + createdSubject.getId())).body(createdSubject);
    }

    /**
     * API Cập nhật môn học (Chỉ cho ROLE_TEACHER)
     * PUT /api/subjects/{id}
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<SubjectDto> updateSubject(@PathVariable Integer id, @Valid @RequestBody SubjectDto subjectDto) {
        // (Logic nâng cao: nên kiểm tra xem giáo viên này có phải là người tạo môn học không)
        SubjectDto updatedSubject = subjectService.updateSubject(id, subjectDto);
        return ResponseEntity.ok(updatedSubject);
    }

    /**
     * API Xóa môn học (Chỉ cho ROLE_TEACHER)
     * DELETE /api/subjects/{id}
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public ResponseEntity<Void> deleteSubject(@PathVariable Integer id) {
        // (Logic nâng cao: nên kiểm tra xem giáo viên này có phải là người tạo môn học không)
        subjectService.deleteSubject(id);
        return ResponseEntity.noContent().build(); // Trả về 204 No Content
    }
}