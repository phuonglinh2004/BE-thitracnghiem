//package com.example.bethitracnghiem.repository;
//
//import com.example.bethitracnghiem.entity.ExamResult;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//@Repository
//public interface ExamResultRepository extends JpaRepository<ExamResult, Integer> {
//    // Repository này chủ yếu dùng để lưu kết quả
//}

package com.example.bethitracnghiem.repository;

import com.example.bethitracnghiem.entity.ExamResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List; // <-- THÊM IMPORT NÀY

@Repository
public interface ExamResultRepository extends JpaRepository<ExamResult, Integer> {

    // --- THÊM HÀM NÀY VÀO ---
    // (Tìm tất cả kết quả thi của một sinh viên theo username)
    List<ExamResult> findByStudentUsername(String username);
}