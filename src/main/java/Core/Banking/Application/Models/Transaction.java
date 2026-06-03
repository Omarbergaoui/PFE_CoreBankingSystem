package Core.Banking.Application.Models;

import Core.Banking.Application.Enums.TransactionStatus;
import Core.Banking.Application.Enums.TransactionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String transactionNumber;

    @Column(unique = true)
    private String reference;

    private BigDecimal amount;
    private BigDecimal fees;

    private String currency;

    private String description;

    private LocalDateTime createdAt;
    private LocalDateTime processedAt;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    @ManyToOne
    @JoinColumn(name = "source_account_id")
    private Account sourceAccount;

    @ManyToOne
    @JoinColumn(name = "target_account_id")
    private Account targetAccount;
}