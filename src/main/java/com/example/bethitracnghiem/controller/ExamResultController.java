//package com.example.bethitracnghiem.controller;
//
//import com.example.bethitracnghiem.entity.ExamResult;
//import com.example.bethitracnghiem.repository.ExamResultRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/results")
//public class ExamResultController {
//
//    @Autowired
//    private ExamResultRepository examResultRepository;
//
//    /**
//     * API: Xem chi tiết kết quả thi
//     * GET /api/results/{id}
//     */
//    @GetMapping("/{id}")
//    @PreAuthorize("isAuthenticated()") // Sinh viên hoặc Giáo viên đều xem được
//    public ResponseEntity<ExamResult> getResultById(@PathVariable Integer id) {
//        ExamResult result = examResultRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Result not found"));
//
//        return ResponseEntity.ok(result);
//    }
//}

package com.example.bethitracnghiem.controller;

import com.example.bethitracnghiem.entity.ExamResult;
import com.example.bethitracnghiem.repository.ExamResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication; // <-- THÊM IMPORT NÀY
import org.springframework.web.bind.annotation.*;

import java.util.List; // <-- THÊM IMPORT NÀY

@RestController
@RequestMapping("/api/results")
public class ExamResultController {

    @Autowired
    private ExamResultRepository examResultRepository;

    /**
     * API: Xem chi tiết 1 kết quả (Đã có)
     * GET /api/results/{id}
     */
    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ExamResult> getResultById(@PathVariable Integer id) {
        ExamResult result = examResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Result not found"));
        return ResponseEntity.ok(result);
    }

    /**
     * === THÊM API MỚI NÀY ===
     * API: Lấy Lịch sử thi của User đang đăng nhập
     * GET /api/results/my-history
     */
//    @GetMapping("/my-history")
//    @PreAuthorize("hasRole('STUDENT')") // Chỉ sinh viên mới xem được
//    public ResponseEntity<List<ExamResult>> getMyExamHistory(Authentication authentication) {
//        String username = authentication.getName();
//        // Gọi hàm mới tạo ở Bước 1
//        List<ExamResult> results = examResultRepository.findByStudentUsername(username);
//        return ResponseEntity.ok(results);
//    }

    // Dùng hasAuthority để so sánh chính xác chuỗi 'ROLE_STUDENT' trong Database
    @GetMapping("/my-history")
//    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<ExamResult>> getMyExamHistory(Authentication authentication) {
       // --- THÊM ĐOẠN LOG NÀY ĐỂ SOI LỖI ---
                System.out.println("=== DEBUG CHECK ===");
        System.out.println("User đang gọi API: " + authentication.getName());
        System.out.println("Quyền (Role) của User này: " + authentication.getAuthorities());
        System.out.println("===================");
        // ------------------------------------
        String username = authentication.getName();
        List<ExamResult> results = examResultRepository.findByStudentUsername(username);
        return ResponseEntity.ok(results);
    }

}