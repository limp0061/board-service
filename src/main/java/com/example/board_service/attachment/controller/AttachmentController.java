package com.example.board_service.attachment.controller;

import com.example.board_service.attachment.dto.UploadFileResult;
import com.example.board_service.attachment.service.AttachmentService;
import com.example.board_service.common.exception.ApiResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class AttachmentController {

    private final AttachmentService attachmentService;

    @PostMapping(value = "/{id}/attachments", consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<List<UploadFileResult>>> uploadAttachment(
            @PathVariable Long id,
            @RequestParam List<MultipartFile> files
    ) {
        List<UploadFileResult> uploadFileResults = attachmentService.attachFiles(id, files);

        return ResponseEntity.ok(ApiResponse.success(uploadFileResults));
    }

    @GetMapping("/{id}/attachments")
    public ResponseEntity<ApiResponse<List<UploadFileResult>>> getAttachments(@PathVariable Long id) {
        List<UploadFileResult> uploadFileResults = attachmentService.getAttachments(id);
        return ResponseEntity.ok(ApiResponse.success(uploadFileResults));
    }
}
