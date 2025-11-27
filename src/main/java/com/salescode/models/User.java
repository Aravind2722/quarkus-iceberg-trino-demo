package com.salescode.models;

import java.time.Instant;

public class User {
    public long id;
    public String name;
    public Instant createdAt;

    public User() {
    }

    public User(long id, String name, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
    }
}
