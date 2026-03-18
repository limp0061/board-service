package com.example.board_service.common.file.handler;

import com.example.board_service.attachment.domain.StoreType;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class FileHandlerFactory {

    private final Map<StoreType, FileHandler> handlers;

    public FileHandlerFactory(List<FileHandler> fileHandlers) {
        handlers = fileHandlers.stream()
                .collect(Collectors.toMap(FileHandler::getStoreType, f -> f));
    }

    public FileHandler getFileHandler(StoreType storeType) {
        return handlers.get(storeType);
    }
}
