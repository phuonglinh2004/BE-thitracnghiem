package com.example.bethitracnghiem.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class ExamSubmissionDto {

    @NotNull
    @Valid // Kiểm tra các phần tử bên trong List
    private List<StudentAnswerDto> answers;
}