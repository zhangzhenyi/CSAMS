package com.csams.controller;

import com.csams.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 文件上传控制器
 */
@Tag(name = "文件上传", description = "文件上传相关接口")
@RestController
@RequestMapping("/api/file")
@RequiredArgsConstructor
@Slf4j
public class FileUploadController {

    @Value("${file.upload.path:./uploads}")
    private String uploadPath;

    @Operation(summary = "上传文件")
    @PostMapping("/upload")
    public Result<Map<String, Object>> upload(@RequestParam("file") MultipartFile file) {
        try {
            // 检查文件是否为空
            if (file.isEmpty()) {
                return Result.error("文件不能为空");
            }

            // 检查文件大小 (限制100MB)
            long maxSize = 100 * 1024 * 1024;
            if (file.getSize() > maxSize) {
                return Result.error("文件大小不能超过100MB");
            }

            // 获取原始文件名
            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null) {
                return Result.error("文件名不能为空");
            }

            // 获取文件扩展名
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            
            // 生成新的文件名
            String newFilename = UUID.randomUUID().toString() + extension;

            // 创建上传目录
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // 保存文件
            Path filePath = Paths.get(uploadPath, newFilename);
            Files.write(filePath, file.getBytes());

            // 计算文件哈希值
            String fileHash = calculateFileHash(filePath);

            // 返回文件信息
            Map<String, Object> fileInfo = new HashMap<>();
            fileInfo.put("filename", newFilename);
            fileInfo.put("originalFilename", originalFilename);
            fileInfo.put("filePath", filePath.toString());
            fileInfo.put("fileSize", file.getSize());
            fileInfo.put("fileHash", fileHash);
            fileInfo.put("contentType", file.getContentType());

            log.info("File uploaded successfully: {}", newFilename);

            return Result.success(fileInfo);
        } catch (IOException e) {
            log.error("File upload failed", e);
            return Result.error("文件上传失败: " + e.getMessage());
        }
    }

    @Operation(summary = "批量上传文件")
    @PostMapping("/batchUpload")
    public Result<Map<String, Object>> batchUpload(@RequestParam("files") MultipartFile[] files) {
        Map<String, Object> result = new HashMap<>();
        int successCount = 0;
        int failCount = 0;

        for (MultipartFile file : files) {
            try {
                if (!file.isEmpty()) {
                    // 调用单个文件上传逻辑
                    Result<Map<String, Object>> uploadResult = upload(file);
                    if (uploadResult.getCode() == 200) {
                        successCount++;
                    } else {
                        failCount++;
                    }
                }
            } catch (Exception e) {
                log.error("File upload failed: {}", file.getOriginalFilename(), e);
                failCount++;
            }
        }

        result.put("totalCount", files.length);
        result.put("successCount", successCount);
        result.put("failCount", failCount);

        return Result.success(result);
    }

    /**
     * 计算文件哈希值(MD5)
     */
    private String calculateFileHash(Path filePath) throws IOException {
        byte[] fileBytes = Files.readAllBytes(filePath);
        return org.apache.commons.codec.digest.DigestUtils.md5Hex(fileBytes);
    }
}
