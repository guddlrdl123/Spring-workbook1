package com.springboot.workbook1.components.storage;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Profile("prod")
public class S3FileStorage implements FileStorage {
    @Override
    public String upload(String fileName, byte[] data) {
        // 실제 S3 대신 로그만 출력 (Mock)
        log.info("[S3 MOCK] s3://my-bucket/{} ({} bytes) 업로드", fileName, data.length);
        return "s3://my-bucket/"+fileName;
    }

    @Override
    public byte[] download(String fileId) {
        log.info("[S3 MOCK] {} 다운로드 요청", fileId);
        return new byte[0];
    }

    @Override
    public void delete(String fileId) {
        log.info("[S3 MOCK] {} 삭제 요청", fileId);
    }

    @Override
    public String getStorageType() {
        return "S3";
    }
}
