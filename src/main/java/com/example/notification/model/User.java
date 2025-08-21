package com.example.notification.model;

import lombok.Data;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@Data
@EntityScan
public class User {

    private final int id;
    String firstname;
    String lastname;
    String phone_No;
    String email;
    String preferences;

    public User(int id) {
        this.id = id;
    }
}