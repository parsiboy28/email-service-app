package com.practice.email_service_app.consumer;

import com.practice.email_service_app.dto.UserDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class UserCreatedConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserCreatedConsumer.class);

    @RabbitListener(queues = {"user.created.queue"})
    public void createMessageConsumer(UserDto userDto) {
        LOGGER.info("Message Received -> {}", userDto);
    }
}
