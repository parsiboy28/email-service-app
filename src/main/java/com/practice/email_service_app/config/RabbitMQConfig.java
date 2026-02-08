package com.practice.email_service_app.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    //defining the queue names
    @Value("${rabbitmq.user_created_queue.name}")
    private String userCreatedQueueName;
    @Value("${rabbitmq.user_get_queue.name}")
    private String userGetQueueName;
    @Value("${rabbitmq.user_get_all_queue.name}")
    private String userGetAllQueueName;
    @Value("${rabbitmq.users_delete_queue.name}")
    private String userDeleteQueueName;

    //defining the queue beans
    @Bean
    public Queue userCreatedQueue() {
        return new Queue(userCreatedQueueName);
    }
    @Bean
    public Queue userGetQueue() {
        return new Queue(userGetQueueName);
    }
    @Bean
    public Queue userGetAllQueue() {
        return new Queue(userGetAllQueueName);
    }
    @Bean
    public Queue userDeleteQueue() {
        return new Queue(userDeleteQueueName);
    }

    //defining the exchange name
    @Value("${rabbitmq.users_exchange.name}")
    private String userExchangeName;

    //defining the exchange bean
    @Bean
    public TopicExchange userExchange() {
        return new TopicExchange(userExchangeName);
    }

    //binding the queues to the exchange
    @Bean
    public Binding createdBinding(TopicExchange userExchange) {
        return BindingBuilder.bind(userCreatedQueue())
                .to(userExchange)
                .with("user.created");
    }
    @Bean
    public Binding getBinding(TopicExchange userExchange) {
        return BindingBuilder.bind(userGetQueue())
                .to(userExchange)
                .with("user.get");
    }
    @Bean
    public Binding getAllBinding(TopicExchange userExchange) {
        return BindingBuilder.bind(userGetAllQueue())
                .to(userExchange)
                .with("user.get.all");
    }
    @Bean
    public Binding deletetBinding(TopicExchange userExchange) {
        return BindingBuilder.bind(userDeleteQueue())
                .to(userExchange)
                .with("user.delete");
    }

    //setting up a converter to convert raw message to json
    @Bean
    public MessageConverter converter() {
        return new JacksonJsonMessageConverter();
    }

    //making a rabbitTemplate bean and adding the converter to the object
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter converter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter);
        return rabbitTemplate;
    }

}
