package com.springboot.workbook1.service;

import com.springboot.workbook1.processor.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
@Retry(maxAttempts = 3, delay = 500)
public class ExternalApiService {
}
