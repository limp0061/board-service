package com.example.board_service.common.file.url;

import com.example.board_service.attachment.domain.StoreType;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class FileUrlGeneratorFactory {

    private final Map<StoreType, FileUrlGenerator> generators;

    public FileUrlGeneratorFactory(List<FileUrlGenerator> fileUrlGenerators) {
        generators = fileUrlGenerators.stream()
                .collect(Collectors.toMap(FileUrlGenerator::getStoreType, f -> f));
    }

    public FileUrlGenerator getFileUrlGenerator(StoreType storeType) {
        return generators.get(storeType);
    }
}
