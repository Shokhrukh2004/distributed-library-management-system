package org.example.event;

import java.time.Instant;
import java.util.UUID;

public record LoanReturnedEvent(
        UUID eventId,
        int loanId,
        int memberId,
        int bookId,
        String bookTitle,
        Instant returnedAt
)
{}
