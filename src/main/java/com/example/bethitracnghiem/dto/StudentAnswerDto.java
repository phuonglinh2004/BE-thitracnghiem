package com.example.bethitracnghiem.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StudentAnswerDto {

    @NotNull
    private Integer questionId;

    // Dùng cho SINGLE/MULTIPLE_CHOICE (gửi dạng "123,125")
    private String selectedOptionIds;

    // Dùng cho FILL_IN_BLANK
    private String answerText;
}