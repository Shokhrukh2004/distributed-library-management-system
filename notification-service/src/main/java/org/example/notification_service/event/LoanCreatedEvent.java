package org.example.notification_service.event;

import java.time.Instant;
import java.util.UUID;

public record LoanCreatedEvent(
        UUID eventId,
        int loanId,
        int memberId,
        int bookId,
        String bookTitle,
        Instant createdAt
) {
}
