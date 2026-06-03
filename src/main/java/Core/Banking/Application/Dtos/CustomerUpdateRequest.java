package Core.Banking.Application.Dtos;

import Core.Banking.Application.Enums.CustomerType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record CustomerUpdateRequest(

        String firstName,
        String lastName,

        LocalDate dateOfBirth,

        @Email(message = "Invalid email format")
        String email,

        @Pattern(regexp = "^[0-9]{8,15}$", message = "Invalid phone number")
        String phoneNumber,

        String address,
        String city,
        String country,
        String postalCode,

        String occupation,

        CustomerType type
) {}