package com.practice.email_service_app.consumer;

import com.practice.email_service_app.dto.UserDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserGetAllConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserGetAllConsumer.class);

    @RabbitListener(queues = {"user.get.all.queue"})
    public void getMessageConsumer(List<UserDto> userDtoList) {
        LOGGER.info("Message Received -> {}", userDtoList.toString());
    }

}
