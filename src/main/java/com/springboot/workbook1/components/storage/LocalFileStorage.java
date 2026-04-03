package com.springboot.workbook1.components.storage;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Component
@Slf4j
@Profile("dev")
public class LocalFileStorage implements FileStorage {

    // 파일이 저장될 디렉터리 경로 지정...
    private final Path storageDir = Path.of(System.getProperty("java.id.tmpdir"), "workbook1");

    @Override
    public String upload(String fileName, byte[] data) {
        try {
            // 업로드 처리
            Files.createDirectories(storageDir); // 없으면 디렉터리 생성
            String fileId = UUID.randomUUID()+ "_"+fileName;
            Path target = storageDir.resolve(fileId); // 업로드 파일에 대한 정보.
            // 데이터 처리
            Files.write(target, data);
            log.info("[LOCAL] 파일 저장 완료 : {}", target);
            return fileId;

        }catch (IOException e){
            throw new RuntimeException("파일 저장 실패"+e);
        }

    }

    @Override
    public byte[] download(String fileId) {
        try {
            // storageDir을 download에서 사용한 이유 : 저장된 위치를 정확하게 지정하기 위해서...
            return Files.readAllBytes(storageDir.resolve(fileId));
        }catch (IOException e) {
            throw new RuntimeException("파일 없음 " + fileId, e);
        }
    }

    @Override
    public void delete(String fileId) {
        try {
            Files.deleteIfExists(storageDir.resolve(fileId));
            log.info("[LOCAL] 파일 삭제 : {}", fileId);
        }catch (IOException e) {
            throw new RuntimeException("파일 삭제 실패 ", e);
        }
    }

    @Override
    public String getStorageType() {
        return "LOCAL";
    }
}
