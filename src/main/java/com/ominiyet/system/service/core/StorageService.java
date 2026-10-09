package com.ominiyet.system.service.core;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface StorageService {

    String uploadFile(MultipartFile file, String folder);

    List<String> uploadFiles(List<MultipartFile> files, String folder);

    void deleteFile(String fileUrl);
}
