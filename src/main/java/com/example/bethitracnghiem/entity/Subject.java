//package com.example.bethitracnghiem.entity;
//
//import jakarta.persistence.*;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Entity
//@Table(name = "subjects")
//@Data
//@NoArgsConstructor
//public class Subject {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    @Column(nullable = false)
//    private String name;
//
//    @Lob // Dùng @Lob cho kiểu TEXT để lưu được mô tả dài
//    private String description;
//
//    // Liên kết với giáo viên đã tạo ra môn học này
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "created_by_user_id")
//    private User createdBy;
//}

package com.example.bethitracnghiem.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "subjects")
@Data
@NoArgsConstructor
// 👇 Cũng bỏ qua proxy của Hibernate
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Lob // Dùng @Lob cho kiểu TEXT để lưu được mô tả dài
    private String description;

    // Liên kết với giáo viên đã tạo ra môn học này
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_user_id")
    private User createdBy;
}
