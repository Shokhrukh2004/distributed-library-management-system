package org.example.outbox;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class OutBoxWriter {

    private final OutboxEventRepository repo;
    private final ObjectMapper mapper;

    public OutBoxWriter(OutboxEventRepository repo, ObjectMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public void write(UUID eventId, String eventType, Object event){
        try{
            String payload = mapper.writeValueAsString(event);
            repo.save(new OutboxEvent(eventId, eventType, payload, Instant.now()));
        }   catch (JsonProcessingException e){
            throw new IllegalStateException("Cannot serialize event" + eventId, e);
        }
    }
}
