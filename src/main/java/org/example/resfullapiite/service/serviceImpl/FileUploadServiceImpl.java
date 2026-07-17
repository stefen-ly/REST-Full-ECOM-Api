package org.example.resfullapiite.service.serviceImpl;

import lombok.RequiredArgsConstructor;

import org.example.resfullapiite.dto.fileDto.FileResponse;
import org.example.resfullapiite.entity.FileUpload;
import org.example.resfullapiite.mapper.FileUploadMapper;
import org.example.resfullapiite.repository.FileRepository;
import org.example.resfullapiite.service.FileUploadService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileUploadServiceImpl implements FileUploadService {
    private final FileRepository fileRepository;
    private final FileUploadMapper fileUploadMapper;
    @Value("${file.storage-location}")
    private String fileStorageLocation;
    @Override
    public FileResponse upload(MultipartFile file) {
        return uploadFile(file);
    }

    @Override
    public List<FileResponse> uploadMultipleFiles(List<MultipartFile> files) {
        return List.of();
    }

    @Override
    public FileResponse findByName(String name) {
        return null;
    }

    @Override
    public Page<FileResponse> findAll(int pageNumber, int pageSize) {
        return null;
    }

    @Override
    public void deleteByName(String name) {

    }

    private FileResponse uploadFile(MultipartFile file) {
        String name = UUID.randomUUID().toString();
        String ext = Objects.requireNonNull(file.getOriginalFilename())
                .substring(file.getOriginalFilename().lastIndexOf(".")+1);
        String filename = name + "."+ext ;

        Path path = Paths.get(fileStorageLocation+ filename);

        try{
            Files.copy(
                    file.getInputStream(),
                    path
            );
        }catch(IOException exception){
            throw new IllegalArgumentException("Error uploading file");
        }
        var fileUpload = new FileUpload();
        fileUpload.setName(name);
        fileUpload.setExtension(ext);
        fileUpload.setCaption("ISTAD media service ");
        fileUpload.setSize(file.getSize());
        fileUpload.setMediaType(file.getContentType());

        fileRepository.save(fileUpload);
        return  fileUploadMapper.mapToResponse(fileUpload);
    }

}
