package Core.Banking.Application.Dtos;

import Core.Banking.Application.Enums.CustomerType;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record CustomerSearchRequest(
        String customerNumber,

        @Email(message = "Invalid Email")
        String email,

        @Pattern(regexp = "\\d{6,20}", message = "Invalid national ID")
        String nationalId,

        @Pattern(regexp = "\\d{8,15}", message = "Invalid phone number")
        String phoneNumber,

        @Size(max = 50)
        String firstName,

        @Size(max = 50)
        String lastName,

        @Size(max = 50)
        String city,

        @Size(max = 50)
        String country,

        CustomerType type,

        LocalDate fromBirthDate,
        LocalDate toBirthDate,

        @Size(max = 100)
        String keyword

) {}