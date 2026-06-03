package Core.Banking.Application.Models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("CURRENT")
@Getter
@Setter
public class CurrentAccount extends Account {
    private double overdraftLimit;
}