package com.example.board_service.attachment.dto;

import com.example.board_service.attachment.domain.Attachment;

public record UploadFileResult(
        Long attachmentId,
        String originalFileName,
        String url,
        Long fileSize
) {
    public static UploadFileResult from(Attachment attachment, String url) {
        return new UploadFileResult(
                attachment.getId(),
                attachment.getOriginalName(),
                url,
                attachment.getFileSize()
        );
    }
}
