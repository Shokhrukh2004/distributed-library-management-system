package org.example.notification_service.processed;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Persistable;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "processed_message")
@NoArgsConstructor
public class ProcessedMessage implements Persistable<UUID> {

    @Id
    @Column(name = "message_id")
    private UUID messageId;

    @Column
    private Instant processedAt;

    public ProcessedMessage(UUID messageId) {
        this.messageId = messageId;
        this.processedAt = Instant.now();
    }

    @Override
    public UUID getId() {
        return messageId;
    }

    @Override
    public boolean isNew() {
        return true;
    }


}
