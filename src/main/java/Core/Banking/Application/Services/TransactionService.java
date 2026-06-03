package Core.Banking.Application.Services;

import Core.Banking.Application.Dtos.TransactionResponseDTO;
import Core.Banking.Application.Enums.TransactionType;
import Core.Banking.Application.Mapper.TransactionMapper;
import Core.Banking.Application.Models.Transaction;
import Core.Banking.Application.Repository.AccountRepository;
import Core.Banking.Application.Repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final TransactionMapper transactionMapper;

    public List<TransactionResponseDTO> getByAccount(Long id) {
        List<Transaction> transactions =
                transactionRepository.findAllByAccountId(id);

        return transactions.stream()
                .map(transactionMapper::toDTO)
                .toList();
    }

    public TransactionResponseDTO getTransactionByReference(String email, String reference) {

        Transaction tx = transactionRepository
                .findByReferenceAndUserEmail(reference, email)
                .orElseThrow(() -> new RuntimeException("Transaction not found or not authorized"));

        return transactionMapper.toDTO(tx);
    }

}