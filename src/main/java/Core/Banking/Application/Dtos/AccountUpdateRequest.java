package Core.Banking.Application.Dtos;

import Core.Banking.Application.Enums.AccountStatus;
import jakarta.validation.constraints.PositiveOrZero;

public record AccountUpdateRequest(
        AccountStatus status,

        @PositiveOrZero(message = "Interest rate must be >= 0")
        Double interestRate,

        @PositiveOrZero(message = "Minimum balance must be >= 0")
        Double minimumBalance,

        @PositiveOrZero(message = "Overdraft limit must be >= 0")
        Double overdraftLimit
) {
}
