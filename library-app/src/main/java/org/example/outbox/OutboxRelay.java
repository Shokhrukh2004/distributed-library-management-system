package org.example.outbox;


import org.example.config.RabbitConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageBuilder;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;

@Component
public class OutboxRelay {

    private static final Logger log = LoggerFactory.getLogger(OutboxRelay.class);

    private final OutboxEventRepository repo;
    private final RabbitTemplate rabbit;

    @Value("${lab.outbox.crash-after-send:false}")
    private boolean crashAfterSend;


    public OutboxRelay(OutboxEventRepository repo, RabbitTemplate rabbit) {
        this.repo = repo;
        this.rabbit = rabbit;
    }

    @Scheduled(fixedRate = 1000)
    @Transactional
    public void publishPending() {
        for(OutboxEvent event : repo.findTop100BySentAtIsNullOrderByCreatedAtAsc()){
            Message message = MessageBuilder
                    .withBody(event.getPayload().getBytes(StandardCharsets.UTF_8))
                    .setContentType(MessageProperties.CONTENT_TYPE_JSON)
                    .setMessageId(event.getId().toString())
                    .build();

            try{
                rabbit.send(RabbitConfig.LOAN_EXCHANGE, event.getEventType(), message);

                if(crashAfterSend){
                    log.error("LAB: simulated crash after sending {} but before marking it sent", event.getId());
                    Runtime.getRuntime().halt(1);
                }

                event.markSent();
                log.info("Published outbox event {} ({})", event.getId(), event.getEventType());
            } catch (AmqpException e) {
                log.warn("RabbitMQ unavailable will retry: {}", e.getMessage());
                break;
            }
        }
    }

}
