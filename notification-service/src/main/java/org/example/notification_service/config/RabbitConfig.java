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
    public static final String LOAN_CREATED_QUEUE = "notifications.loan-created";
    public static final String LOAN_RETURNED_QUEUE = "notifications.loan-returned";
    public static final String LOAN_CREATED_KEY = "loan.created";
    public static final String LOAN_RETURNED_KEY = "loan.returned";


    @Bean
    public TopicExchange loanEventExchange() {
        return new TopicExchange(LOAN_EXCHANGE);
    }

    @Bean
    public Queue loanCreatedQueue() {
        return new Queue(LOAN_CREATED_QUEUE);
    }

    @Bean
    public Queue loanReturnedQueue() {
        return new Queue(LOAN_RETURNED_QUEUE);
    }

    @Bean
    public Binding loanCreatedBinding(Queue loanCreatedQueue,
                                      TopicExchange exchange) {
        return BindingBuilder
                .bind(loanCreatedQueue)
                .to(exchange)
                .with(LOAN_CREATED_KEY);
    }

    @Bean
    public Binding loanReturnedBinding(Queue loanReturnedQueue,
                                TopicExchange loanExchange) {
        return BindingBuilder
                .bind(loanReturnedQueue)
                .to(loanExchange)
                .with(LOAN_RETURNED_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
