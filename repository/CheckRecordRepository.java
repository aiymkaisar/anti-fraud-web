package com.example.practice3.repository;

import com.example.practice3.model.CheckRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CheckRecordRepository extends JpaRepository<CheckRecord, Long> {
    List<CheckRecord> findByUserIdOrderByCheckedAtDesc(Long userId);
}
