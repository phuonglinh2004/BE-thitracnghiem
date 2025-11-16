package com.example.bethitracnghiem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "passages")
@Data
@NoArgsConstructor
public class Passage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Lob // Dùng @Lob vì nội dung đoạn văn có thể rất dài
    @Column(nullable = false)
    private String content;

    // Liên kết ngược lại với Chương
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chapter_id") // Cho phép NULL nếu đoạn văn này chung cho cả môn học
    private Chapter chapter;
}