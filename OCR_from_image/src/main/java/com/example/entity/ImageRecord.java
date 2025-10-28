package com.example.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ImageRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    @Column(columnDefinition = "LONGTEXT")
    private String extractedText;

    private LocalDateTime createdAt;

    public ImageRecord() {}

    public ImageRecord(String fileName, String extractedText) {
        this.fileName = fileName;
        this.extractedText = extractedText;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getFileName() { return fileName; }
    public String getExtractedText() { return extractedText; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setFileName(String fileName) { this.fileName = fileName; }
    public void setExtractedText(String extractedText) { this.extractedText = extractedText; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
