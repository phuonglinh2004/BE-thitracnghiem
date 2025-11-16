//package com.example.bethitracnghiem.entity;
//
//import jakarta.persistence.*;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import org.hibernate.annotations.CreationTimestamp;
//import com.fasterxml.jackson.annotation.JsonProperty;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Entity
//@Table(name = "exams")
//@Data
//@NoArgsConstructor
//public class Exam {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    @Column(nullable = false)
//    private String title;
//
//    @Column(nullable = false)
//    private int durationMinutes; // Thời gian làm bài (phút)
//
//    @CreationTimestamp // Tự động lấy giờ hiện tại khi tạo
//    private LocalDateTime createdAt;
//    @JsonProperty("isActive")
//    private boolean isActive = false; // Đề thi đã được phép thi hay chưa
//
//    // --- Liên kết ---
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "subject_id")
//    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
//    private Subject subject; // Đề thi này thuộc môn nào
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "creator_id")
//    @com.fasterxml.jackson.annotation.JsonIgnore
//    private User creator; // Giáo viên tạo đề
//
//    // Liên kết 1-N với bảng trung gian ExamQuestion
//    @OneToMany(mappedBy = "exam", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<ExamQuestion> examQuestions;
//}

package com.example.bethitracnghiem.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // <-- THÊM IMPORT
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "exams")
@Data
@NoArgsConstructor
// Thêm dòng này vào đầu Class để tránh lỗi Proxy cho Exam
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private int durationMinutes; // Thời gian làm bài (phút)

    @CreationTimestamp // Tự động lấy giờ hiện tại khi tạo
    private LocalDateTime createdAt;
    @JsonProperty("isActive")
    private boolean isActive = false; // Đề thi đã được phép thi hay chưa

    // --- Liên kết ---

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id")
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Subject subject; // Đề thi này thuộc môn nào

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private User creator; // Giáo viên tạo đề

    // Liên kết 1-N với bảng trung gian ExamQuestion
    @OneToMany(mappedBy = "exam", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExamQuestion> examQuestions;
}