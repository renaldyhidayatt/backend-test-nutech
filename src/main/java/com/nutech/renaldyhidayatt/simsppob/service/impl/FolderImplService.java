package com.nutech.renaldyhidayatt.simsppob.service.impl;

import java.io.File;

import org.springframework.stereotype.Service;

import com.nutech.renaldyhidayatt.simsppob.service.FolderService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FolderImplService implements FolderService {
    @Override
    public String createFolder(String basePath, String name) {
        String folderPath = basePath + File.separator + name;

        File folder = new File(folderPath);

        if (!folder.exists() && !folder.mkdirs()) {
            return null;
        }

        return folderPath;
    }
}
