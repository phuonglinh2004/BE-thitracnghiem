package com.example.bethitracnghiem.repository;

import com.example.bethitracnghiem.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Integer> {
    // Lấy các đề thi theo môn học
    List<Exam> findBySubjectId(Integer subjectId);
}