package com.springboot.workbook1.pool;

import lombok.Getter;

// fake connection 객체

@Getter
public class Connection {
    private final int id;
    private boolean closed = false;

    public Connection(int id) {
        this.id = id;
    }

    public void close() {
        this.closed = true;
        System.out.println("Connection #" + id + "closed");
    }
}