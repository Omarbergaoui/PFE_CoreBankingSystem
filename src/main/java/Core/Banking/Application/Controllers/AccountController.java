package Core.Banking.Application.Controllers;

import Core.Banking.Application.Dtos.AccountCreateRequest;
import Core.Banking.Application.Dtos.AccountResponse;
import Core.Banking.Application.Dtos.AccountUpdateRequest;
import Core.Banking.Application.Models.Account;
import Core.Banking.Application.Services.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public AccountResponse create(@RequestBody @Valid AccountCreateRequest request) {
        return accountService.create(request);
    }

    @GetMapping("/AccountNumber/{accountNumber}")
    public AccountResponse getByAccountNumber(@PathVariable String accountNumber, @RequestParam String email) {
        return accountService.getByAccountNumberAndEmail(accountNumber, email);
    }


    @GetMapping("/id/{id}")
    public AccountResponse getById(@PathVariable Long id) {
        return accountService.getById(id);
    }

    @GetMapping("/customer/{customerId}")
    public List<AccountResponse> getByCustomer(@PathVariable Long customerId) {
        return accountService.getByCustomerId(customerId);
    }

    @GetMapping("/customerEmail")
    public List<AccountResponse> getByEmail(@RequestParam String email) {
        return accountService.getByCustomerEmail(email);
    }

    @GetMapping("/customerNumber")
    public List<AccountResponse> getByCustomerNumber(@RequestParam String CustomerNumber){
        return accountService.getByCustomerNumber(CustomerNumber);
    }

    @PutMapping("/{id}")
    public AccountResponse update(@PathVariable Long id, @RequestBody AccountUpdateRequest request) {
        return accountService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        accountService.delete(id);
    }
}