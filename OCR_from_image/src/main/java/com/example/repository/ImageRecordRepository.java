package com.example.repository;

import com.example.entity.ImageRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRecordRepository extends JpaRepository<ImageRecord, Long> {
}
