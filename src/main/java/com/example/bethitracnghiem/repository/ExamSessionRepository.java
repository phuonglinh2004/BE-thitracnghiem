package com.example.bethitracnghiem.repository;

import com.example.bethitracnghiem.entity.ExamSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExamSessionRepository extends JpaRepository<ExamSession, Integer> {

    // Tìm phiên thi đang diễn ra của sinh viên
    Optional<ExamSession> findByStudentIdAndExamIdAndStatus(Integer studentId, Integer examId, com.example.bethitracnghiem.entity.ExamStatus status);
}