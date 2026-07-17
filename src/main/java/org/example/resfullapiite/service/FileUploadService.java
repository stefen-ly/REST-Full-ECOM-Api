package org.example.resfullapiite.service;

import org.example.resfullapiite.dto.fileDto.FileResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public interface FileUploadService {
    FileResponse upload(MultipartFile file);
    List<FileResponse> uploadMultipleFiles(List<MultipartFile> files);
    FileResponse findByName(String name);
    Page<FileResponse> findAll(int pageNumber, int pageSize);
    void deleteByName(String name);
}
