package Core.Banking.Application.Mapper;

import Core.Banking.Application.Dtos.AccountCreateRequest;
import Core.Banking.Application.Dtos.AccountResponse;
import Core.Banking.Application.Enums.AccountType;
import Core.Banking.Application.Models.Account;
import Core.Banking.Application.Models.CurrentAccount;
import Core.Banking.Application.Models.SavingsAccount;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(target = "accountNumber", expression = "java(mask(account.getAccountNumber()))")
    @Mapping(target = "type", expression = "java(resolveType(account))")
    @Mapping(target = "customerName", expression = "java(account.getCustomer().getFirstName() + \" \" + account.getCustomer().getLastName())")
    AccountResponse toDto(Account account);
    default String mask(String acc) {
        if (acc == null || acc.length() < 4) return "****";
        return "**** **** " + acc.substring(acc.length() - 4);
    }

    default AccountType resolveType(Account account) {
        if (account instanceof SavingsAccount) return AccountType.SAVING;
        if (account instanceof CurrentAccount) return AccountType.CURRENT;
        return null;
    }
}