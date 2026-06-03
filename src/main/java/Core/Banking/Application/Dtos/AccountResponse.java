package Core.Banking.Application.Dtos;

import Core.Banking.Application.Enums.AccountStatus;
import Core.Banking.Application.Enums.AccountType;
import Core.Banking.Application.Enums.Currency;

import java.time.LocalDateTime;

public record AccountResponse(
        String accountNumber,

        double balance,
        double availableBalance,

        Currency currency,

        AccountStatus status,

        AccountType type,

        Double interestRate,
        Double minimumBalance,
        Double overdraftLimit,

        String customerName,
        LocalDateTime  createdAt
) {}