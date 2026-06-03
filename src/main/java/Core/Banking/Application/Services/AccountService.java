package Core.Banking.Application.Services;

import Core.Banking.Application.Constants.AccountDefaults;
import Core.Banking.Application.Dtos.AccountCreateRequest;
import Core.Banking.Application.Dtos.AccountResponse;
import Core.Banking.Application.Dtos.AccountUpdateRequest;
import Core.Banking.Application.Enums.AccountStatus;
import Core.Banking.Application.Exceptions.AccountNotFoundException;
import Core.Banking.Application.Exceptions.CustomerNotFoundException;
import Core.Banking.Application.Mapper.AccountMapper;
import Core.Banking.Application.Models.Account;
import Core.Banking.Application.Models.CurrentAccount;
import Core.Banking.Application.Models.Customer;
import Core.Banking.Application.Models.SavingsAccount;
import Core.Banking.Application.Repository.AccountRepository;
import Core.Banking.Application.Repository.CustomerRepository;
import jakarta.validation.constraints.Email;
import org.springframework.transaction.annotation.Transactional;
import Core.Banking.Application.Enums.AccountType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountMapper mapper;

    @Transactional
    public AccountResponse create(AccountCreateRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(CustomerNotFoundException::new);

        Account account;

        if (request.type() == AccountType.SAVING) {

            SavingsAccount acc = new SavingsAccount();
            acc.setInterestRate(AccountDefaults.SAVINGS_INTEREST_RATE);
            acc.setMinimumBalance(AccountDefaults.SAVINGS_MIN_BALANCE);
            account = acc;

        } else {

            CurrentAccount acc = new CurrentAccount();
            acc.setOverdraftLimit(AccountDefaults.CURRENT_OVERDRAFT_LIMIT);
            account = acc;
        }

        account.setAccountNumber(generateAccountNumber());
        account.setBalance(0.0);
        account.setAvailableBalance(0.0);
        account.setStatus(AccountStatus.ACTIVE);
        account.setCreatedAt(LocalDateTime.now());
        account.setUpdatedAt(LocalDateTime.now());
        account.setCustomer(customer);

        return mapper.toDto(accountRepository.save(account));
    }

    private String generateAccountNumber() {
        return "ACC-" + UUID.randomUUID().toString().replace("-", "").substring(0, 10).toUpperCase();
    }

    @Transactional(readOnly = true)
    public AccountResponse getById(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(AccountNotFoundException::new);

        return mapper.toDto(account);
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> getByCustomerId(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(CustomerNotFoundException::new);

        return accountRepository.findByCustomer(customer)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public AccountResponse update(Long id, AccountUpdateRequest request) {

        Account account = accountRepository.findById(id)
                .orElseThrow(AccountNotFoundException::new);

        if (request.status() != null) {
            account.setStatus(request.status());
        }

        if (account instanceof SavingsAccount savings) {

            if (request.interestRate() != null) {
                savings.setInterestRate(request.interestRate());
            }

            if (request.minimumBalance() != null) {
                savings.setMinimumBalance(request.minimumBalance());
            }
        }

        if (account instanceof CurrentAccount current) {

            if (request.overdraftLimit() != null) {
                current.setOverdraftLimit(request.overdraftLimit());
            }
        }

        account.setUpdatedAt(LocalDateTime.now());
        return mapper.toDto(accountRepository.save(account));
    }

    public void delete(Long id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(AccountNotFoundException::new);

        accountRepository.delete(account);
    }

    public List<AccountResponse> getByCustomerEmail(String email) {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(CustomerNotFoundException::new);

        return accountRepository.findByCustomer(customer)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public List<AccountResponse> getByCustomerNumber(String customerNumber) {
        Customer customer = customerRepository.findByCustomerNumber(customerNumber)
                .orElseThrow(CustomerNotFoundException::new);

        return accountRepository.findByCustomer(customer)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public AccountResponse getByAccountNumberAndEmail(String accountNumber, String email) {
        Account account = accountRepository.findByAccountNumberAndCustomerEmail(accountNumber,email)
                .orElseThrow(AccountNotFoundException::new);
        return mapper.toDto(account);
    }
}