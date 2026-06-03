package Core.Banking.Application.Models;

import Core.Banking.Application.Enums.CustomerType;
import Core.Banking.Application.Enums.IdType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String customerNumber;

    private String firstName;

    private String lastName;

    private LocalDate dateOfBirth;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String nationalId;

    @Enumerated(EnumType.STRING)
    private IdType idType;

    @Column(unique = true)
    private String phoneNumber;

    private String address;
    private String city;
    private String country;
    private String postalCode;

    private String occupation;

    @Enumerated(EnumType.STRING)
    private CustomerType type;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<Account> accounts;
}
