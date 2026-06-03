package Core.Banking.Application.Dtos;

import Core.Banking.Application.Enums.CustomerType;
import Core.Banking.Application.Enums.IdType;

import java.time.LocalDate;

public record CustomerInformationResponse(
        String customerNumber,
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        String email,
        String nationalId,
        IdType idType,
        String phoneNumber,
        String address,
        String city,
        String country,
        String postalCode,
        String occupation,
        CustomerType type
) {
}