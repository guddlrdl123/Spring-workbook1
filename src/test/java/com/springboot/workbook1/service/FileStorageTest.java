package com.springboot.workbook1.service;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("dev")
public class FileStorageTest {
    @Autowired
    FileService fileService;

    @Test
    void uploadAndDownload_ShouldReturnSameData() {
        byte[] data = "Hello Spring!!".getBytes();
        String fileId = fileService.saveFile("test.txt", data);

        byte[] downloaded = fileService.loadFile(fileId);

        assertThat(downloaded).isEqualTo(data);
    }

    @Test
    void delete_ShouldRemoveFile(){
        String fileId = fileService.saveFile("temp.txt", "tmp".getBytes());
        fileService.removeFile(fileId);

        // 오류가 발생할 것을 전제로 테스트 진행...
        org.junit.jupiter.api.Assertions.assertThrows(
                RuntimeException.class,
                () -> fileService.loadFile(fileId)
        );
    }
}
