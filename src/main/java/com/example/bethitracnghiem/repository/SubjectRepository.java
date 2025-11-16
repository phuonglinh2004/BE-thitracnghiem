package com.example.bethitracnghiem.repository;

import com.example.bethitracnghiem.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {
    // Tìm các môn học được tạo bởi một giáo viên cụ thể
    List<Subject> findByCreatedById(Integer userId);
}