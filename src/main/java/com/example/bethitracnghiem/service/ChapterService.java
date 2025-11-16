package com.example.bethitracnghiem.service;

import com.example.bethitracnghiem.dto.ChapterDto;
import com.example.bethitracnghiem.entity.Chapter;
import com.example.bethitracnghiem.entity.Subject;
import com.example.bethitracnghiem.repository.ChapterRepository;
import com.example.bethitracnghiem.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChapterService {

    @Autowired
    private ChapterRepository chapterRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    // Lấy tất cả chương của 1 môn học
    public List<ChapterDto> getChaptersBySubject(Integer subjectId) {
        if (!subjectRepository.existsById(subjectId)) {
            throw new RuntimeException("Subject not found with id: " + subjectId);
        }

        List<Chapter> chapters = chapterRepository.findBySubjectId(subjectId);
        return chapters.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // Lấy 1 chương
    public ChapterDto getChapterById(Integer chapterId) {
        Chapter chapter = chapterRepository.findById(chapterId)
                .orElseThrow(() -> new RuntimeException("Chapter not found with id: " + chapterId));
        return convertToDto(chapter);
    }

    // Tạo chương mới
    public ChapterDto createChapter(Integer subjectId, ChapterDto chapterDto) {
        // Tìm môn học cha để gán vào
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found with id: " + subjectId));

        Chapter chapter = new Chapter();
        chapter.setName(chapterDto.getName());
        chapter.setDescription(chapterDto.getDescription());
        chapter.setSubject(subject); // Gán môn học cha

        Chapter savedChapter = chapterRepository.save(chapter);
        return convertToDto(savedChapter);
    }

    // Cập nhật chương
    public ChapterDto updateChapter(Integer chapterId, ChapterDto chapterDto) {
        Chapter chapter = chapterRepository.findById(chapterId)
                .orElseThrow(() -> new RuntimeException("Chapter not found with id: " + chapterId));

        chapter.setName(chapterDto.getName());
        chapter.setDescription(chapterDto.getDescription());

        // Không cho phép đổi subjectId của chương

        Chapter updatedChapter = chapterRepository.save(chapter);
        return convertToDto(updatedChapter);
    }

    // Xóa chương
    public void deleteChapter(Integer chapterId) {
        if (!chapterRepository.existsById(chapterId)) {
            throw new RuntimeException("Chapter not found with id: " + chapterId);
        }
        // (Cẩn thận: sau này cần xử lý xóa các câu hỏi/đoạn văn liên quan)
        chapterRepository.deleteById(chapterId);
    }

    // --- Hàm tiện ích để chuyển đổi Entity -> DTO ---
    private ChapterDto convertToDto(Chapter chapter) {
        ChapterDto dto = new ChapterDto();
        dto.setId(chapter.getId());
        dto.setName(chapter.getName());
        dto.setDescription(chapter.getDescription());
        if (chapter.getSubject() != null) {
            dto.setSubjectId(chapter.getSubject().getId());
        }
        return dto;
    }
}