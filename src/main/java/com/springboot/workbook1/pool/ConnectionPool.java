package com.springboot.workbook1.pool;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

@Slf4j
@Component
public class ConnectionPool {
    // ConnectionPool에 Connect을 10개
    private static final int POOL_SIZE = 10;

    // Que 형식으로 처리함
    private final Deque<Connection> pool = new ArrayDeque<>();
    private final List<Connection> allConnection = new ArrayList<>();

    // 빈 초기화 후 딱 한 번 실행 - 커넥션 풀 준비
    @PostConstruct
    public void init(){
        for (int i=1; i<=POOL_SIZE; i++){
            Connection conn = new Connection(i);
            pool.add(conn);
            allConnection.add(conn);
        }
        log.info("[ConnectionPool] 초기화 완료 - {} 개 커넥션 생성", POOL_SIZE);
    }

    // Connection을 반환하는 메서드 선언
    public Connection getConnection() {
        Connection conn = pool.poll(); // 처음 넣은 데이터를 빼내는 작업.
        // conn이 null인 경우는 pool의 더이상 커넥션 객체가 없는 경우.
        if (conn == null) throw new IllegalStateException("사용 가능한 커넥션이 없음");
        log.debug("[ConnectionPool] Connection #{} 대출", conn.getId());
        return conn;
    }

    // releaseConnection 메서드
    public void releaseConnection(Connection conn) {
        pool.push(conn);
        log.debug("[ConnectionPool] Connection #{} 반납 - 풀 잔여 : {}", conn.getId(), pool.size());
    }

    public int available() {return pool.size();}

    // 애플리케이션 종료 직전 실행 - 리소스 정리
    @PreDestroy
    public void destroy() {
        allConnection.forEach(Connection::close);
        log.info("[ConnectionPoll] 모든 커넥션 반환 완료");
    }
}
