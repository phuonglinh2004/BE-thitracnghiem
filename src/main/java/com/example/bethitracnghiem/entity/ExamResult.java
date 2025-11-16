package com.example.bethitracnghiem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "exam_results")
@Data
@NoArgsConstructor
public class ExamResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(precision = 5, scale = 2)
    private BigDecimal totalScore;

    private int totalQuestions;
    private int correctAnswers;

    @CreationTimestamp
    private LocalDateTime completedAt;

    // --- Liên kết ---

    // Kết quả này của phiên thi nào (UNIQUE)
    @OneToOne
    @JoinColumn(name = "exam_session_id", unique = true)
    private ExamSession examSession;

    // Của sinh viên nào
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private User student;

    // Của đề thi nào
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id")
    private Exam exam;
}