package Core.Banking.Application.Repository;

import Core.Banking.Application.Enums.TransactionType;
import Core.Banking.Application.Models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {
    @Query("""
    SELECT t FROM Transaction t
    WHERE t.sourceAccount.id = :accountId
       OR t.targetAccount.id = :accountId
""")
    List<Transaction> findAllByAccountId(@Param("accountId") Long accountId);

    @Query("""
    SELECT t FROM Transaction t
    LEFT JOIN t.sourceAccount sa
    LEFT JOIN sa.customer sc
    LEFT JOIN t.targetAccount ta
    LEFT JOIN ta.customer tc
    WHERE t.reference = :reference
    AND (
        (sc.email = :email)
        OR
        (tc.email = :email)
    )
""")
    Optional<Transaction> findByReferenceAndUserEmail(
            String reference,
            String email
    );
}