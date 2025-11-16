package com.example.bethitracnghiem.dto;

import com.fasterxml.jackson.annotation.JsonProperty; // <-- THÊM IMPORT NÀY
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OptionDto {
    @NotNull
    private String content;

    // Thêm @JsonProperty để ép Jackson hiểu đúng tên trường JSON
    @JsonProperty("isCorrect")
    private boolean isCorrect;
}