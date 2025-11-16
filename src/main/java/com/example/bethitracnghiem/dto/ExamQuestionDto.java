package com.example.bethitracnghiem.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ExamQuestionDto {

    @NotNull
    private Integer questionId; // ID của câu hỏi từ Ngân hàng câu hỏi

    // Điểm cho câu hỏi này (có thể null, nếu null thì lấy mặc định)
    private BigDecimal points;
}