package com.example.bethitracnghiem.dto;

import lombok.Data;

@Data
public class ChapterDto {
    private Integer id;
    private String name;
    private String description;

    // Chúng ta cần biết chương này thuộc môn học nào
    private Integer subjectId;
}