package com.example.bethitracnghiem.repository;

import com.example.bethitracnghiem.entity.Option;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OptionRepository extends JpaRepository<Option, Integer> {
    // Thường chúng ta không cần truy vấn Option riêng lẻ
    // mà sẽ lấy thông qua Question
}