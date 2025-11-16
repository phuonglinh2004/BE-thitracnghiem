package com.example.bethitracnghiem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;
@Data
public class ExamRequestDto {

    @NotNull
    private String title;

    @NotNull
    @Min(1) // Thời gian thi ít nhất 1 phút
    private int durationMinutes;

    @NotNull
    private Integer subjectId;
    @JsonProperty("isActive")
    private boolean isActive = false;
}