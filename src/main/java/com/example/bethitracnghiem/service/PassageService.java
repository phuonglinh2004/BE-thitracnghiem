package com.example.bethitracnghiem.service;

import com.example.bethitracnghiem.dto.PassageDto;
import com.example.bethitracnghiem.entity.Chapter;
import com.example.bethitracnghiem.entity.Passage;
import com.example.bethitracnghiem.repository.ChapterRepository;
import com.example.bethitracnghiem.repository.PassageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PassageService {

    @Autowired
    private PassageRepository passageRepository;

    @Autowired
    private ChapterRepository chapterRepository;

    // Lấy tất cả đoạn văn của 1 chương
    public List<PassageDto> getPassagesByChapter(Integer chapterId) {
        if (!chapterRepository.existsById(chapterId)) {
            throw new RuntimeException("Chapter not found with id: " + chapterId);
        }

        List<Passage> passages = passageRepository.findByChapterId(chapterId);
        return passages.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // Tạo đoạn văn mới
    public PassageDto createPassage(Integer chapterId, PassageDto passageDto) {
        Chapter chapter = chapterRepository.findById(chapterId)
                .orElseThrow(() -> new RuntimeException("Chapter not found with id: " + chapterId));

        Passage passage = new Passage();
        passage.setContent(passageDto.getContent());
        passage.setChapter(chapter); // Gán chương cha

        Passage savedPassage = passageRepository.save(passage);
        return convertToDto(savedPassage);
    }

    // Lấy 1 đoạn văn
    public PassageDto getPassageById(Integer passageId) {
        Passage passage = passageRepository.findById(passageId)
                .orElseThrow(() -> new RuntimeException("Passage not found with id: " + passageId));
        return convertToDto(passage);
    }

    // Cập nhật đoạn văn
    public PassageDto updatePassage(Integer passageId, PassageDto passageDto) {
        Passage passage = passageRepository.findById(passageId)
                .orElseThrow(() -> new RuntimeException("Passage not found with id: " + passageId));

        passage.setContent(passageDto.getContent());
        // (Không cho đổi chapterId)

        Passage updatedPassage = passageRepository.save(passage);
        return convertToDto(updatedPassage);
    }

    // Xóa đoạn văn
    public void deletePassage(Integer passageId) {
        if (!passageRepository.existsById(passageId)) {
            throw new RuntimeException("Passage not found with id: " + passageId);
        }
        // (Cẩn thận: sau này cần xóa các câu hỏi liên quan)
        passageRepository.deleteById(passageId);
    }

    // --- Hàm tiện ích để chuyển đổi Entity -> DTO ---
    private PassageDto convertToDto(Passage passage) {
        PassageDto dto = new PassageDto();
        dto.setId(passage.getId());
        dto.setContent(passage.getContent());
        if (passage.getChapter() != null) {
            dto.setChapterId(passage.getChapter().getId());
        }
        return dto;
    }
}