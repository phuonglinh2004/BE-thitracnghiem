//package com.example.bethitracnghiem.entity;
//
//import jakarta.persistence.*;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import com.fasterxml.jackson.annotation.JsonProperty;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Entity
//@Table(name = "exam_sessions")
//@Data
//@NoArgsConstructor
//public class ExamSession {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    private LocalDateTime startTime;
//    private LocalDateTime endTime; // Thời gian sinh viên nộp bài
//
//    @Enumerated(EnumType.STRING)
//    private ExamStatus status = ExamStatus.NOT_STARTED; // Dùng Enum
//
//    // --- Liên kết ---
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "student_id", nullable = false)
//    private User student; // Sinh viên nào
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "exam_id", nullable = false)
//    private Exam exam; // Thi đề nào
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "proctor_id")
//    @com.fasterxml.jackson.annotation.JsonIgnore
//    private User proctor; // Cán bộ coi thi (có thể NULL)
//
//    // Liên kết 1-N với các câu trả lời của sinh viên
//    @OneToMany(mappedBy = "examSession", cascade = CascadeType.ALL, orphanRemoval = true)
//    @com.fasterxml.jackson.annotation.JsonIgnore
//    private List<StudentAnswer> studentAnswers;
//}
package com.example.bethitracnghiem.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // <-- THÊM IMPORT
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "exam_sessions")
@Data
@NoArgsConstructor
public class ExamSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @Enumerated(EnumType.STRING)
    private ExamStatus status = ExamStatus.NOT_STARTED;

    // --- SỬA Ở ĐÂY ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    // Dòng này giúp tránh lỗi khi chuyển User (Student) sang JSON
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "password", "roles"})
    private User student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id", nullable = false)
    // Dòng này giúp tránh lỗi khi chuyển Exam sang JSON
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Exam exam;
    // ----------------

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proctor_id")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private User proctor;

    @OneToMany(mappedBy = "examSession", cascade = CascadeType.ALL, orphanRemoval = true)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<StudentAnswer> studentAnswers;
}