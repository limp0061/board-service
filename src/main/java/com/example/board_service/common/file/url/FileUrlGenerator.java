package com.example.board_service.common.file.url;

import com.example.board_service.attachment.domain.StoreType;

public interface FileUrlGenerator {

    String generateFileUrl(String storedPath);

    StoreType getStoreType();
}
