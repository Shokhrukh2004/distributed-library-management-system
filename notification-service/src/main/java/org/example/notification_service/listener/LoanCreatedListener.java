package org.example.notification_service.listener;

import org.example.notification_service.config.RabbitConfig;
import org.example.notification_service.event.LoanCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class LoanCreatedListener {
    private static final Logger log = LoggerFactory.getLogger(LoanCreatedListener.class);

    @RabbitListener(queues = RabbitConfig.NOTIFICATION_QUEUE)
    public void onLoanCreated(LoanCreatedEvent event){
        log.info("Sending email to member {}: you borrowed \"{}\" (loanId={}, eventId={})",
                event.memberId(), event.bookTitle(), event.loanId(), event.eventId());
    }
}
