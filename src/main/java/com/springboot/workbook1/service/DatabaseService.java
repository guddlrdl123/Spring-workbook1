package com.springboot.workbook1.service;

import com.springboot.workbook1.pool.Connection;
import com.springboot.workbook1.pool.ConnectionPool;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class DatabaseService {
    private final ConnectionPool pool;

    public String executeQuery(String sql) {
        Connection conn = pool.getConnection();
        try {
            log.info("[DB Connection #{} 으로 쿼리 실행: {}]", conn.getId(), sql);
            Thread.sleep(10);
            return "결과 : " +sql;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        } finally {
            pool.releaseConnection(conn); // finally로 반드시 반납 처리
        }
    }
}
