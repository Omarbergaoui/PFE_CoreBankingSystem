package Core.Banking.Application.Controllers;

import Core.Banking.Application.Dtos.TransactionResponseDTO;
import Core.Banking.Application.Enums.TransactionType;
import Core.Banking.Application.Models.Transaction;
import Core.Banking.Application.Services.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/account/{accountId}")
    public List<TransactionResponseDTO> getByAccount(@PathVariable Long accountId) {
        return transactionService.getByAccount(accountId);
    }

    @GetMapping("/reference")
    public TransactionResponseDTO getByReference(
            @RequestParam String email,
            @RequestParam String reference
    ) {
        return transactionService.getTransactionByReference(email, reference);
    }



    /*@GetMapping("/accounts/{accountNumber}/transactions")
    public List<TransactionResponseDTO> getTransactions(@PathVariable String accountNumber, @RequestParam(required = false) TransactionType type) {
        return transactionService.getTransactions(accountNumber, type);
    }*/

}
