package com.practice.email_service_app.producer;

import com.practice.email_service_app.dto.UserDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserProducer {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserProducer.class);

    private RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.users_exchange.name}")
    private String exchangeName;

    //injecting dependency beans
    public UserProducer(RabbitTemplate rabbitTemplate, TopicExchange exchange) {
        this.rabbitTemplate = rabbitTemplate;
    }

    //sending message to user.created.queue
    public void createMessage(UserDto userDto) {
        LOGGER.info("Sending message to user.created.queue -> {}", userDto.toString());
        rabbitTemplate.convertAndSend(exchangeName, "user.created", userDto);
    }
    //sending message to user.get.queue
    public void getMessage(UserDto userDto) {
        LOGGER.info("Sending message to user.get.queue -> {}", userDto.toString());
        rabbitTemplate.convertAndSend(exchangeName, "user.get", userDto);
    }
    //sending message to user.get.all.queue
    public void getAllMessage(List<UserDto> userDtoList) {
        LOGGER.info("Sending message to user.get.all.queue -> {}", userDtoList.toString());
        rabbitTemplate.convertAndSend(exchangeName, "user.get.all", userDtoList);
    }
    //sending message to user.delete.queue
    public void deleteMessage(UserDto userDto) {
        LOGGER.info("Sending message to user.delete.queue -> {}", userDto.toString());
        rabbitTemplate.convertAndSend(exchangeName, "user.delete", userDto);
    }
}
