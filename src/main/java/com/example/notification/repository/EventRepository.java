package com.example.notification.repository;

import com.example.notification.dto.EventDto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<EventDto,String> {
}
