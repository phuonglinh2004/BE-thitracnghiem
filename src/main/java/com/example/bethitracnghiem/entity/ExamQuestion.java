package com.example.bethitracnghiem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "exam_questions")
@Data
@NoArgsConstructor
public class ExamQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Lấy `BigDecimal` để lưu điểm cho chính xác (giống `DECIMAL` trong SQL)
    @Column(precision = 5, scale = 2) // Giống DECIMAL(5, 2)
    private BigDecimal points = BigDecimal.valueOf(1.0); // Điểm mặc định

    // --- Liên kết ---

    // Liên kết với Đề thi
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id", nullable = false)
    @JsonIgnore
    private Exam exam;

    // Liên kết với Câu hỏi
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;
}