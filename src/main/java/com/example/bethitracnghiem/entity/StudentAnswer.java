package com.example.bethitracnghiem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "student_answers")
@Data
@NoArgsConstructor
public class StudentAnswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // --- Liên kết ---

    // Thuộc về phiên thi nào
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_session_id", nullable = false)
    @JsonIgnore // Tránh vòng lặp JSON
    private ExamSession examSession;

    // Trả lời cho câu hỏi nào
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    // --- Nội dung trả lời ---

    // Dùng cho SINGLE/MULTIPLE_CHOICE (lưu dạng "123,125")
    private String selectedOptionIds;

    // Dùng cho FILL_IN_BLANK
    @Lob
    private String answerText;

    // --- Kết quả (sau khi chấm) ---

    // Dùng Boolean (kiểu đối tượng) để có thể là null (chưa chấm)
    private Boolean isCorrect;

    @Column(precision = 5, scale = 2)
    private BigDecimal pointsEarned;
}