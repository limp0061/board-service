package com.example.board_service.attachment.service;

import com.example.board_service.attachment.domain.Attachment;
import com.example.board_service.attachment.domain.StoreType;
import com.example.board_service.attachment.dto.UploadFileResult;
import com.example.board_service.attachment.repository.AttachmentRepository;
import com.example.board_service.common.exception.BusinessException;
import com.example.board_service.common.exception.ErrorCode;
import com.example.board_service.common.file.handler.FileHandler;
import com.example.board_service.common.file.handler.FileHandlerFactory;
import com.example.board_service.common.file.url.FileUrlGenerator;
import com.example.board_service.common.file.url.FileUrlGeneratorFactory;
import com.example.board_service.post.domain.Post;
import com.example.board_service.post.repository.PostRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AttachmentService {

    @Value("${file.store-type}")
    private StoreType storeType;

    private final AttachmentRepository attachmentRepository;
    private final PostRepository postRepository;
    private final FileHandlerFactory fileHandlerFactory;
    private final FileUrlGeneratorFactory fileUrlGeneratorFactory;

    @Transactional
    public List<UploadFileResult> attachFiles(Long postId, List<MultipartFile> files) {
        Post post = postRepository.findById(postId).
                orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));

        if (files == null || files.isEmpty()) {
            throw new BusinessException(ErrorCode.FILE_EMPTY);
        }

        FileHandler fileHandler = fileHandlerFactory.getFileHandler(storeType);
        FileUrlGenerator fileUrlGenerator = fileUrlGeneratorFactory.getFileUrlGenerator(storeType);

        return files.stream()
                .map(file -> {
                            String savedFilePath = fileHandler.uploadFile(file);

                            Attachment attachment = Attachment.builder()
                                    .storedPath(savedFilePath)
                                    .post(post)
                                    .originalName(file.getOriginalFilename())
                                    .fileSize(file.getSize())
                                    .storeType(storeType)
                                    .build();

                            attachmentRepository.save(attachment);

                            String url = fileUrlGenerator.generateFileUrl(savedFilePath);

                            return UploadFileResult.from(attachment, url);
                        }
                )
                .toList();
    }

    public List<UploadFileResult> getAttachments(Long postId) {

        Post post = postRepository.findById(postId).
                orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));

        List<Attachment> attachments = attachmentRepository.findByPostId(post.getId());

        return attachments.stream()
                .map(attachment -> {
                    FileUrlGenerator generator =
                            fileUrlGeneratorFactory.getFileUrlGenerator(attachment.getStoreType());

                    String url = generator.generateFileUrl(attachment.getStoredPath());
                    return UploadFileResult.from(attachment, url);
                })
                .toList();
    }
}
