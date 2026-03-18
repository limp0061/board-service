package com.example.board_service.common.file.handler;

import com.example.board_service.attachment.domain.StoreType;
import org.springframework.web.multipart.MultipartFile;

public interface FileHandler {

    String uploadFile(MultipartFile file);

    StoreType getStoreType();
}
