package com.example.bethitracnghiem.repository;

import com.example.bethitracnghiem.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {

    // Tìm câu hỏi theo Môn học
    List<Question> findBySubjectId(Integer subjectId);

    // Tìm câu hỏi theo Chương
    List<Question> findByChapterId(Integer chapterId);

    // Tìm câu hỏi theo Đoạn văn
    List<Question> findByPassageId(Integer passageId);
}