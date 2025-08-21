package com.example.notification.service;

import com.example.notification.exception.NotificationSvcException;
import com.example.notification.repository.EventRepository;
import com.example.notification.dto.EventDto;
import com.example.notification.model.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;

import static com.example.notification.model.EventTypes.*;

    public class EventService {

        @Autowired
        EventRepository eventRepository;

        public ResponseBody saveEvent(EventDto eventDto) throws NotificationSvcException {
            String msg=buildMessage(eventDto);
            Notification notification=new Notification();
            notification.setUserId(eventDto.getUserId());
            notification.setChannel("EMAIL");
            notification.setContent(msg);
            notification.setType(String.valueOf(eventDto.getEventTypes()));
            notification.setCreatedAt(LocalDate.now());

            eventRepository.save(notification);

            return
        }

        public String buildMessage(EventDto eventDto) throws NotificationSvcException {
            switch (eventDto.getEventTypes())
            {
                case Order_Placed:
                    return "Hi user"+eventDto.getUserId()+"Order id #" +eventDto.getOrderId()+"has been Placed.";
                case Payment_Failed:
                    return "Hi user"+eventDto.getUserId()+"your payment for order id#"+eventDto.getOrderId()+"has failed.Please try again after sometime.";
                case Festival_Sale:
                    return "Hi user"+eventDto.getUserId()+"the festival Sale has started.Grab your Wishlist items at half price.";
                case Order_Shipped:
                    return "Hi user"+eventDto.getUserId()+". Your Order #"+eventDto.getOrderId()+"has shipped.";
                case Out_for_Delivery:
                    return "Hi user"+eventDto.getUserId()+". Your order #"+eventDto.getOrderId()+"is out for delivery.";
                default:
                    throw new NotificationSvcException("Unexpected value: " + eventDto.getEventTypes());
            }
        }
    }




