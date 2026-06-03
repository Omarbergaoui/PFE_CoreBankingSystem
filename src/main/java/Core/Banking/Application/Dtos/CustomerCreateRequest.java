package Core.Banking.Application.Dtos;

import Core.Banking.Application.Enums.CustomerType;
import Core.Banking.Application.Enums.IdType;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CustomerCreateRequest(

        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,

        @NotNull(message = "Date of birth is required")
        @Past(message = "Date of birth must be in the past")
        LocalDate dateOfBirth,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @NotBlank(message = "National ID is required")
        String nationalId,

        @NotNull(message = "ID type is required")
        IdType idType,

        @NotBlank(message = "Phone number is required")
        @Pattern(regexp = "^[0-9]{8,15}$", message = "Invalid phone number")
        String phoneNumber,

        @NotBlank(message = "Address is required")
        String address,

        @NotBlank(message = "City is required")
        String city,

        @NotBlank(message = "Country is required")
        String country,

        @NotBlank(message = "Postal code is required")
        String postalCode,

        String occupation,

        CustomerType type
) {}