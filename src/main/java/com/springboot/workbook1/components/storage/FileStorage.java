package com.springboot.workbook1.components.storage;

public interface FileStorage {
    /**
        파일 저장
        @return 접근 가능한 URL 또는 파일 ID

    */
    String upload(String fileName, byte[] data);
    byte[] download(String fileId);
    void delete(String fileId);

    String getStorageType(); // 어떤 저장소인지 식별용

}
