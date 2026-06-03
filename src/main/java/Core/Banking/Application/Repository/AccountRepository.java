package Core.Banking.Application.Repository;

import Core.Banking.Application.Models.Account;
import Core.Banking.Application.Models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Arrays;
import java.util.Optional;
import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
    List<Account> findByCustomer(Customer customer );
    Optional<Account> findByAccountNumberAndCustomerEmail(String accountNumber, String email);
}