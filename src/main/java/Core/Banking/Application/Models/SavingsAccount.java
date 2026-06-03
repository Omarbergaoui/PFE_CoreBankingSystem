package Core.Banking.Application.Models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("SAVINGS")
@Getter
@Setter
public class SavingsAccount extends Account {
    private double interestRate;
    private double minimumBalance;
}