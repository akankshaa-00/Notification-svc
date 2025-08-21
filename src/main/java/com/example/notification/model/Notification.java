package com.example.notification.model;

import jakarta.persistence.Entity;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Notification {

    String id;
    String content;

    String type;
    String Channel;
    String userId;
    String status;
    LocalDate createdAt;
    LocalDate sendAt;
}