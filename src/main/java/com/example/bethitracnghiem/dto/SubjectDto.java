package com.example.bethitracnghiem.dto;

import lombok.Data;

@Data
public class SubjectDto {
    private Integer id;
    private String name;
    private String description;

    // Chúng ta chỉ cần trả về ID và Tên của người tạo
    private Integer createdById;
    private String createdByName;
}