package com.springboot.workbook1.service;

import static org.assertj.core.api.Assertions.*;

import com.springboot.workbook1.pool.Connection;
import com.springboot.workbook1.pool.ConnectionPool;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(classes = ConnectionPool.class)  // 일부분
//@SpringBootTest  // 전체 로드하는 경우에는 @ActiveProfiles()
// SpringBootTest 시에 이전에 했던 FileStorage에 대한 내용이 같이 올라옴
// 때문에 @ActiveProfiles로 지정해서 처리
//@ActiveProfiles("test")
public class ConnectionPoolTest {

    @Autowired
    ConnectionPool pool;

    @Test
    void singletonCheck_SameInstance() {
        // 싱글톤이면 @Autowired로 여러 번 받아도 동일 인스턴스
        assertThat(pool.available()).isEqualTo(10);
    }

    @Test
    void getAndRelease_ShouldRestoreCount() {
        int before = pool.available();
        Connection conn = pool.getConnection();
        assertThat(pool.available()).isEqualTo(before - 1);

        pool.releaseConnection(conn);
        assertThat(pool.available()).isEqualTo(before);
    }

    @Test
    void exhaustPool_ShouldThrow() {
        // 10개 모두 대출
        Connection[] conns = new Connection[10];
        for (int i = 0; i < 10; i++) conns[i] = pool.getConnection();

        // 11번째 요청 시 예외
        assertThatThrownBy(() -> pool.getConnection())
                .isInstanceOf(IllegalStateException.class);

        // 정리
        for (Connection c : conns) pool.releaseConnection(c);
    }


}
