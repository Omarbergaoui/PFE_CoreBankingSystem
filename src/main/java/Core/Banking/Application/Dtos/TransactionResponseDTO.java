package Core.Banking.Application.Dtos;

import Core.Banking.Application.Enums.Currency;
import Core.Banking.Application.Enums.TransactionStatus;
import Core.Banking.Application.Enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponseDTO(
        String reference,

        BigDecimal amount,
        BigDecimal fees,

        Currency currency,
        String description,

        LocalDateTime createdAt,
        LocalDateTime processedAt,

        TransactionType type,
        TransactionStatus status,

        String sourceAccountNumber,
        String targetAccountNumber
) {
}
