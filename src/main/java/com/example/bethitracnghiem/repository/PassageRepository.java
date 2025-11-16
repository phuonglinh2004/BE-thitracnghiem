package com.example.bethitracnghiem.repository;

import com.example.bethitracnghiem.entity.Passage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PassageRepository extends JpaRepository<Passage, Integer> {

    // Tìm tất cả các đoạn văn thuộc về một chương cụ thể
    List<Passage> findByChapterId(Integer chapterId);
}