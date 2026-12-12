package org.example.notification_service.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String LOAN_EXCHANGE = "loan-events";
    public static final String NOTIFICATION_QUEUE = "notifications";
    public static final String LOAN_CREATED_KEY = "loan.created";

    @Bean
    public TopicExchange loanEventExchange() {
        return new TopicExchange(LOAN_EXCHANGE);
    }

    @Bean
    public Queue notificationQueue() {
        return new Queue(NOTIFICATION_QUEUE);
    }

    @Bean
    public Binding notificationBinding(Queue notificationQueue,
                                TopicExchange loanExchange) {
        return BindingBuilder
                .bind(notificationQueue)
                .to(loanExchange)
                .with(LOAN_CREATED_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
