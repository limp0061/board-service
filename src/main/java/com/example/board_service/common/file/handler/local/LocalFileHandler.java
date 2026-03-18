package com.example.board_service.common.file.handler.local;

import com.example.board_service.attachment.domain.StoreType;
import com.example.board_service.common.exception.BusinessException;
import com.example.board_service.common.exception.ErrorCode;
import com.example.board_service.common.file.handler.AbstractFileHandler;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class LocalFileHandler extends AbstractFileHandler {

    private final String uploadDir;

    public LocalFileHandler(
            @Value("${file.local.upload-dir}") String uploadDir
    ) {
        this.uploadDir = uploadDir;
    }

    @Override
    public String uploadFile(MultipartFile file) {
        validateFile(file);
        String savedFileName = generateFileName(file.getOriginalFilename());

        try {
            Path uploadPath = Paths.get(uploadDir, savedFileName).toAbsolutePath().normalize();

            Files.createDirectories(uploadPath);

            Path targetPath = uploadPath.resolve(savedFileName);

            file.transferTo(targetPath);

            return savedFileName;
        } catch (IOException e) {
            throw new BusinessException(ErrorCode.FAILED_UPLOAD_FILE);
        }
    }

    @Override
    public StoreType getStoreType() {
        return StoreType.LOCAL;
    }
}
