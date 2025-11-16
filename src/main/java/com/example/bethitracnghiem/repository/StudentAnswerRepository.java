package com.example.bethitracnghiem.repository;

import com.example.bethitracnghiem.entity.StudentAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentAnswerRepository extends JpaRepository<StudentAnswer, Integer> {
    // Repository này chủ yếu dùng để lưu câu trả lời
}