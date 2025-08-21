package com.example.notification.controller;

import com.example.notification.dto.EventDto;
import com.example.notification.exception.NotificationSvcException;
import com.example.notification.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

    @Autowired
    EventService eventService;

    public ResponseBody triggerEvent(@RequestBody EventDto eventdto) throws NotificationSvcException {
        return eventService.saveEvent(eventdto);
    }
}
