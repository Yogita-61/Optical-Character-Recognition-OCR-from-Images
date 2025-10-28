package com.example.service;

import com.example.entity.ImageRecord;
import com.example.repository.ImageRecordRepository;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OCRService {

    @Value("${tesseract.datapath}")
    private String tessDataPath;

    private final ImageRecordRepository imageRecordRepository;

    public OCRService(ImageRecordRepository imageRecordRepository) {
        this.imageRecordRepository = imageRecordRepository;
    }

    public ImageRecord processImage(MultipartFile file) {
        try {
            File imageFile = File.createTempFile("upload_", file.getOriginalFilename());
            file.transferTo(imageFile);

            Tesseract tesseract = new Tesseract();
            tesseract.setDatapath(tessDataPath);
            tesseract.setLanguage("eng");

            String extractedText = tesseract.doOCR(imageFile);

            ImageRecord record = new ImageRecord();
            record.setFileName(file.getOriginalFilename());
            record.setExtractedText(extractedText);
            record.setCreatedAt(LocalDateTime.now());

            return imageRecordRepository.save(record);

        } catch (IOException | TesseractException e) {
            throw new RuntimeException("Error processing image: " + e.getMessage());
        }
    }

    public List<ImageRecord> getAllRecords() {
        return imageRecordRepository.findAll();
    }
}
