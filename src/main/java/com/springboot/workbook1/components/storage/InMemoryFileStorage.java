package com.springboot.workbook1.components.storage;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
@Profile("test")
public class InMemoryFileStorage implements FileStorage {

    // 파일 데이터 저장할 메모리 생성
    private final Map<String, byte[]> store = new ConcurrentHashMap<>();

    @Override
    public String upload(String fileName, byte[] data) {
        String fileId = UUID.randomUUID()+"_"+fileName;
        store.put(fileId, data.clone()); // 참조형 데이터이기 때문에 clone()으로 복사
        return fileId;
    }

    @Override
    public byte[] download(String fileId) {
        byte[] data = store.get(fileId);
        // Map 타입은 키값에 데이터가 없으면 null 반환
        if (data == null) throw new RuntimeException("파일 없음" + fileId);
        return data.clone();
    }

    @Override
    public void delete(String fileId) {
        store.remove(fileId);
    }

    @Override
    public String getStorageType() {
        return "IN_MEMORY";
    }

    // 추가로 Map에 저장된 데이터의 갯수 반환
    public int size() {
        return store.size();
    }
}
