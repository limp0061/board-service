package com.example.board_service.common.file.handler;

import com.example.board_service.common.exception.BusinessException;
import com.example.board_service.common.exception.ErrorCode;
import java.util.UUID;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

public abstract class AbstractFileHandler implements FileHandler {

    protected String generateFileName(String originalFileName) {
        return UUID.randomUUID() + extractExtension(originalFileName);
    }

    protected String extractExtension(String filename) {
        if (!StringUtils.hasText(filename) || !filename.contains(".")) {
            throw new BusinessException(ErrorCode.INVALID_FILE_NAME);
        }

        return filename.substring(filename.lastIndexOf("."));
    }

    protected void validateFile(MultipartFile file) {
        if (file.isEmpty()) {
            throw new BusinessException(ErrorCode.FILE_EMPTY);
        }

        String ext = extractExtension(file.getOriginalFilename());

        if (!ext.matches("\\.(jpg|jpeg|png|gif)$")) {
            throw new BusinessException(ErrorCode.INVALID_FILE_EXTENSION);
        }
    }
}
