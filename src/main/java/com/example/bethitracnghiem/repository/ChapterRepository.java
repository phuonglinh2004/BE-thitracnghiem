package com.example.bethitracnghiem.repository;

import com.example.bethitracnghiem.entity.Chapter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChapterRepository extends JpaRepository<Chapter, Integer> {

    // Tìm tất cả các chương thuộc về một môn học cụ thể
    List<Chapter> findBySubjectId(Integer subjectId);
}