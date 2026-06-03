package Core.Banking.Application.Dtos;

import Core.Banking.Application.Enums.AccountType;

import Core.Banking.Application.Enums.Currency;
import jakarta.validation.constraints.*;

public record AccountCreateRequest(

        @NotNull(message = "Account type is required")
        AccountType type,

        @NotNull(message = "Currency is required")
        Currency currency,

        @NotNull(message = "Customer id is required")
        Long customerId
) {}