package com.example.bethitracnghiem.service;

import com.example.bethitracnghiem.dto.SubjectDto;
import com.example.bethitracnghiem.entity.Subject;
import com.example.bethitracnghiem.entity.User;
import com.example.bethitracnghiem.repository.SubjectRepository;
import com.example.bethitracnghiem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private UserRepository userRepository;

    // Lấy tất cả môn học
    public List<SubjectDto> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // Lấy một môn học
    public SubjectDto getSubjectById(Integer subjectId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found with id: " + subjectId));
        return convertToDto(subject);
    }

    // Tạo môn học mới
    public SubjectDto createSubject(SubjectDto subjectDto, String username) {
        // Lấy thông tin giáo viên (người đang đăng nhập)
        User currentUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        Subject subject = new Subject();
        subject.setName(subjectDto.getName());
        subject.setDescription(subjectDto.getDescription());
        subject.setCreatedBy(currentUser); // Gán giáo viên tạo môn học

        Subject savedSubject = subjectRepository.save(subject);
        return convertToDto(savedSubject);
    }

    // Cập nhật môn học
    public SubjectDto updateSubject(Integer subjectId, SubjectDto subjectDto) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found with id: " + subjectId));

        subject.setName(subjectDto.getName());
        subject.setDescription(subjectDto.getDescription());

        Subject updatedSubject = subjectRepository.save(subject);
        return convertToDto(updatedSubject);
    }

    // Xóa môn học
    public void deleteSubject(Integer subjectId) {
        if (!subjectRepository.existsById(subjectId)) {
            throw new RuntimeException("Subject not found with id: " + subjectId);
        }
        // (Cẩn thận: sau này cần xử lý xóa các câu hỏi/chương liên quan)
        subjectRepository.deleteById(subjectId);
    }


    // --- Hàm tiện ích để chuyển đổi Entity -> DTO ---
    private SubjectDto convertToDto(Subject subject) {
        SubjectDto dto = new SubjectDto();
        dto.setId(subject.getId());
        dto.setName(subject.getName());
        dto.setDescription(subject.getDescription());
        if (subject.getCreatedBy() != null) {
            dto.setCreatedById(subject.getCreatedBy().getId());
            dto.setCreatedByName(subject.getCreatedBy().getFullName());
        }
        return dto;
    }
}