//package com.example.bethitracnghiem.entity;
//
//import jakarta.persistence.*;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import java.util.List;
//
//@Entity
//@Table(name = "questions")
//@Data
//@NoArgsConstructor
//public class Question {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    @Lob
//    @Column(nullable = false)
//    private String content;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private QuestionType questionType; // Enum này chúng ta sẽ tạo ngay
//
//    // Dùng cho 'FILL_IN_BLANK'
//    @Lob
//    private String correctAnswerText;
//
//    // --- Các liên kết ---
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "subject_id")
//    private Subject subject;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "chapter_id")
//    private Chapter chapter;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "passage_id")
//    private Passage passage; // Có thể NULL
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "created_by_user_id")
//    private User createdBy;
//
//    // Quan trọng: Liên kết 1-N với Bảng Option
//    // cascade = CascadeType.ALL: Khi xóa 1 câu hỏi, tất cả lựa chọn của nó sẽ bị xóa theo.
//    // orphanRemoval = true: Khi xóa 1 lựa chọn khỏi danh sách này, nó sẽ bị xóa khỏi DB.
//    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
//    private List<Option> options;
//}

package com.example.bethitracnghiem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "questions")
@Data
@NoArgsConstructor
// 👇 Bỏ qua proxy Hibernate khi serialize
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Lob
    @Column(nullable = false)
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestionType questionType; // SINGLE_CHOICE / MULTI_CHOICE / FILL_IN_BLANK ...

    // Dùng cho 'FILL_IN_BLANK'
    @Lob
    private String correctAnswerText;

    // --- Các liên kết ---

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chapter_id")
    private Chapter chapter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "passage_id")
    private Passage passage; // Có thể NULL

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_user_id")
    private User createdBy;

    // Quan trọng: Liên kết 1-N với Option
    @OneToMany(
            mappedBy = "question",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.EAGER
    )
//    @JsonIgnore   // 👈 Tránh vòng lặp Question -> Option -> Question khi trả JSON
    private List<Option> options;
}
