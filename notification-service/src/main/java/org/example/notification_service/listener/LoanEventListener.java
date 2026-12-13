package org.example.notification_service.listener;

import org.example.notification_service.config.RabbitConfig;
import org.example.notification_service.event.LoanCreatedEvent;
import org.example.notification_service.event.LoanReturnedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class LoanEventListener {
    private static final Logger log = LoggerFactory.getLogger(LoanEventListener.class);

    @RabbitListener(queues = RabbitConfig.LOAN_CREATED_QUEUE)
    public void onLoanCreated(LoanCreatedEvent event){
        log.info("Sending email to member {}: you borrowed \"{}\" (loanId={}, eventId={})",
                event.memberId(), event.bookTitle(), event.loanId(), event.eventId());
    }

    @RabbitListener(queues = RabbitConfig.LOAN_RETURNED_QUEUE)
    public void onLoanReturned(LoanReturnedEvent event){
        log.info("Sending email to member {}: you returned \"{}\" (loanId={}, eventId={})",
                event.memberId(), event.bookTitle(), event.loanId(), event.eventId());
    }
}
