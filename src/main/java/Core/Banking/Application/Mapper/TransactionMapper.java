package Core.Banking.Application.Mapper;

import Core.Banking.Application.Dtos.TransactionResponseDTO;
import Core.Banking.Application.Models.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mapping(source = "type", target = "type")
    @Mapping(source = "status", target = "status")
    @Mapping(source = "sourceAccount.accountNumber", target = "sourceAccountNumber")
    @Mapping(source = "targetAccount.accountNumber", target = "targetAccountNumber")
    TransactionResponseDTO toDTO(Transaction transaction);
}