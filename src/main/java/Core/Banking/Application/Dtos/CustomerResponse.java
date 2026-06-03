package Core.Banking.Application.Dtos;

public record CustomerResponse(
        Long id,
        String customerNumber,
        String firstName,
        String lastName,
        String email
) {}
