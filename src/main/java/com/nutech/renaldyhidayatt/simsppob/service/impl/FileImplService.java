package com.nutech.renaldyhidayatt.simsppob.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.nutech.renaldyhidayatt.simsppob.service.FileService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FileImplService implements FileService {
    @Override
    public String createFileImage(MultipartFile file, String filePath) {
        if (file == null || file.isEmpty()) {
            log.warn("File kosong atau tidak ditemukan!");
            return null;
        }

        try {
            Path destinationPath = Path.of(filePath);
            Files.createDirectories(destinationPath.getParent());

            String originalName = file.getOriginalFilename();
            String extension = getValidImageExtension(originalName, file.getContentType());

            String uniqueName = "img-" + UUID.randomUUID() + extension;
            Path targetPath = destinationPath.resolveSibling(uniqueName);

            Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            log.info("File berhasil diupload: {}", targetPath);

            return targetPath.toString();
        } catch (IOException e) {
            log.error("Gagal menyimpan file: {}", e.getMessage(), e);
            return null;
        }
    }

    private String getValidImageExtension(String originalName, String contentType) {
        if (originalName != null && originalName.toLowerCase().endsWith(".jpeg"))
            return ".jpeg";
        if (originalName != null && originalName.toLowerCase().endsWith(".jpg"))
            return ".jpg";

        if (contentType != null) {
            if (contentType.equalsIgnoreCase("image/jpeg"))
                return ".jpeg";
            if (contentType.equalsIgnoreCase("image/jpg"))
                return ".jpg";
        }

        return ".jpg";
    }
}
