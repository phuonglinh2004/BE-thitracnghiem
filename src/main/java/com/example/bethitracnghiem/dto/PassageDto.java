package com.example.bethitracnghiem.dto;

import lombok.Data;

@Data
public class PassageDto {
    private Integer id;
    private String content;

    // Cần biết đoạn văn này thuộc chương nào
    private Integer chapterId;
}