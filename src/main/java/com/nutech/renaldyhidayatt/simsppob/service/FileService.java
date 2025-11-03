package com.nutech.renaldyhidayatt.simsppob.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {
    String createFileImage(MultipartFile file, String filePath);
}
