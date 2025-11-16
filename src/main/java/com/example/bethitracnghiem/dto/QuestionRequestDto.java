package com.example.bethitracnghiem.dto;

import com.example.bethitracnghiem.entity.QuestionType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;


@Data
public class QuestionRequestDto{

    // --- Thông tin câu hỏi ---
    @NotNull
    private String content;

    @NotNull
    private QuestionType questionType;

    // Dùng cho FILL_IN_BLANK
    private String correctAnswerText;

    // --- Thông tin liên kết ---
    private Integer subjectId;
    private Integer chapterId;
    private Integer passageId; // Có thể null

    // --- Danh sách các lựa chọn (Dùng cho SINGLE/MULTIPLE_CHOICE) ---
    // Bây giờ nó trỏ đến class OptionDTO riêng biệt
    private List<OptionDto> options;

    // (Class lồng đã được xóa khỏi đây)
}