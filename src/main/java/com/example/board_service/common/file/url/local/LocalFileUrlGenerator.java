package com.example.board_service.common.file.url.local;

import com.example.board_service.attachment.domain.StoreType;
import com.example.board_service.common.file.url.FileUrlGenerator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Component
public class LocalFileUrlGenerator implements FileUrlGenerator {

    @Value("${file.local.base-url}")
    private String baseUrl;

    @Override
    public String generateFileUrl(String storedPath) {
        String url = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .build()
                .toUriString();

        String fileName = extractFileName(storedPath);

        return url + baseUrl + "/" + fileName;
    }

    @Override
    public StoreType getStoreType() {
        return StoreType.LOCAL;
    }

    private String extractFileName(String path) {
        return path.substring(path.lastIndexOf("/") + 1);
    }
}
