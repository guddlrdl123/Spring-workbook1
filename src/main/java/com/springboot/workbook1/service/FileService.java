package com.springboot.workbook1.service;

import com.springboot.workbook1.components.storage.FileStorage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class FileService {
    private final FileStorage fileStorage; // 프로파일에 따른 구현체 주입

    public String saveFile(String name, byte[] data) {
        log.info("[{}] 파일 저장 요청 : {}", fileStorage.getStorageType(), name);
        return fileStorage.upload(name, data);
    }

    public byte[] loadFile(String fileId){
        return fileStorage.download(fileId);
    }

    public void removeFile(String fileId) {
        fileStorage.delete(fileId);
    }
}
