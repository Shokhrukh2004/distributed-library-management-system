package org.example.notification_service.listener;

import org.example.notification_service.config.RabbitConfig;
import org.example.notification_service.event.LoanCreatedEvent;
import org.example.notification_service.event.LoanReturnedEvent;
import org.example.notification_service.processed.ProcessedMessage;
import org.example.notification_service.processed.ProcessedMessageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class LoanEventListener {
    private static final Logger log = LoggerFactory.getLogger(LoanEventListener.class);

    private final ProcessedMessageRepository processedRepo;

    public LoanEventListener(ProcessedMessageRepository processedRepo) {
        this.processedRepo = processedRepo;
    }

    @Transactional
    @RabbitListener(queues = RabbitConfig.LOAN_CREATED_QUEUE)
    public void onLoanCreated(LoanCreatedEvent event){
        if(alreadyProcessed(event.eventId())){
            return;
        }
        log.info("Sending email to member {}: you borrowed \"{}\" (loanId={}, eventId={})",
                event.memberId(), event.bookTitle(), event.loanId(), event.eventId());
    }

    @Transactional
    @RabbitListener(queues = RabbitConfig.LOAN_RETURNED_QUEUE)
    public void onLoanReturned(LoanReturnedEvent event){
        if(alreadyProcessed(event.eventId())){
            return;
        }
        log.info("Sending email to member {}: you returned \"{}\" (loanId={}, eventId={})",
                event.memberId(), event.bookTitle(), event.loanId(), event.eventId());
    }

    private boolean alreadyProcessed(UUID eventId){
        if(processedRepo.existsById(eventId)){
            log.info("Duplicate event {} ignored", eventId);
            return true;
        }

        processedRepo.saveAndFlush(new ProcessedMessage(eventId));
        return false;
    }
}
