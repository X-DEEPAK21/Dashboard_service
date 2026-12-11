package com.job.dashboard.resume_storage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class ResumeStorageService {

    @Value("${app.upload.dir:uploads/resumes}")
    private String uploadDirectory;

    public String storeResume(MultipartFile file) {

        try {
            Path uploadPath = Paths.get(uploadDirectory)
                    .toAbsolutePath()
                    .normalize();

            Files.createDirectories(uploadPath);

            String fileName = UUID.randomUUID() + ".pdf";

            Path destination = uploadPath.resolve(fileName).normalize();

            if (!destination.startsWith(uploadPath)) {
                throw new RuntimeException("Invalid file path");
            }

            Files.copy(
                    file.getInputStream(),
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );

            return destination.toString();

        } catch (IOException e) {
            throw new RuntimeException("Unable to store resume", e);
        }
    }

    //for storing resume
    public void validateResume(MultipartFile resume) {

        if (resume == null || resume.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Resume is required"
            );
        }

        if (resume.getSize() > 5 * 1024 * 1024) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Resume must be less than 5 MB"
            );
        }

        try {
            byte[] signature = resume.getBytes();

            if (signature.length < 5 ||
                    signature[0] != '%' ||
                    signature[1] != 'P' ||
                    signature[2] != 'D' ||
                    signature[3] != 'F' ||
                    signature[4] != '-') {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Only PDF files are allowed"
                );
            }

        } catch (IOException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Unable to read resume"
            );
        }
    }
}
