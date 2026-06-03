package Core.Banking.Application.Services;

import Core.Banking.Application.Dtos.CustomerCreateRequest;
import Core.Banking.Application.Dtos.CustomerInformationResponse;
import Core.Banking.Application.Dtos.CustomerResponse;
import Core.Banking.Application.Dtos.CustomerUpdateRequest;
import Core.Banking.Application.Enums.CustomerType;
import Core.Banking.Application.Exceptions.CustomerNotFoundException;
import Core.Banking.Application.Exceptions.DuplicateResourceException;
import Core.Banking.Application.Mapper.CustomerMapper;
import Core.Banking.Application.Models.Customer;
import Core.Banking.Application.Repository.CustomerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper mapper;

    @Transactional
    public CustomerResponse create(CustomerCreateRequest request) {
        if (customerRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email already exists");
        }
        if (customerRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new DuplicateResourceException("phone number already exists");
        }
        Customer customer = mapper.toEntity(request);
        customer.setCustomerNumber(
                "CUST-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase()
        );
        if (customer.getType() == null) {
            customer.setType(CustomerType.INDIVIDUAL);
        }
        customer.setCreatedAt(LocalDateTime.now());
        customer.setUpdatedAt(LocalDateTime.now());
        Customer savedCustomer = customerRepository.save(customer);
        return mapper.toDto(savedCustomer);
    }

    @Transactional
    public CustomerResponse update(Long id, CustomerUpdateRequest request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(CustomerNotFoundException::new);
        if (request.email() != null &&
                !request.email().equals(customer.getEmail()) &&
                customerRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email already exists");
        }
        if (request.phoneNumber() != null &&
                !request.phoneNumber().equals(customer.getPhoneNumber()) &&
                customerRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new DuplicateResourceException("phone number already exists");
        }
        mapper.updateCustomer(request, customer);
        customer.setUpdatedAt(LocalDateTime.now());
        return mapper.toDto(customerRepository.save(customer));
    }

    @Transactional
    public void delete(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(CustomerNotFoundException::new);
        customerRepository.delete(customer);
    }

    public CustomerResponse getById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(CustomerNotFoundException::new);
        return mapper.toDto(customer);
    }

    public CustomerInformationResponse getByCustomerNumber(String customerNumber){
        Customer customer = customerRepository.findByCustomerNumber(customerNumber)
                .orElseThrow(()-> new RuntimeException("User not found"));
        return mapper.toInformationDto(customer);
    }

    public Page<CustomerResponse> getAll(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Customer> customers = customerRepository.findAll(pageable);
        return customers.map(mapper::toDto);
    }
    
}
