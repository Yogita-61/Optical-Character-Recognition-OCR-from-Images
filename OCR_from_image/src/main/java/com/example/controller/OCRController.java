package com.example.controller;

import com.example.entity.ImageRecord;
import com.example.service.OCRService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class OCRController {

    @Autowired
    private OCRService ocrService;

    @PostMapping("/upload")
    public ResponseEntity<ImageRecord> uploadImage(@RequestParam("file") org.springframework.web.multipart.MultipartFile file) {
        return ResponseEntity.ok(ocrService.processImage(file));
    }

    @GetMapping("/records")
    public ResponseEntity<List<ImageRecord>> getAllRecords() {
        return ResponseEntity.ok(ocrService.getAllRecords());
    }
}

