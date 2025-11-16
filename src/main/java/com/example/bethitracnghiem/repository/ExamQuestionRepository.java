package com.example.bethitracnghiem.repository;

import com.example.bethitracnghiem.entity.ExamQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExamQuestionRepository extends JpaRepository<ExamQuestion, Integer> {
    // Repository này sẽ tự động xử lý các thao tác CRUD cơ bản
    // Chúng ta không cần thêm method tùy chỉnh ở đây
}