package com.example.notification.dto;

import lombok.Data;

import java.time.LocalDate;


@Data
public class EventDto {

    String id;
    String userId;
    String orderId;
    Enum eventTypes;
    String payload;
    LocalDate createdAt;
}