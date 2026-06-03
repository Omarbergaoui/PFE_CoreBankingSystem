package Core.Banking.Application.Controllers;

import Core.Banking.Application.Dtos.CustomerCreateRequest;
import Core.Banking.Application.Dtos.CustomerInformationResponse;
import Core.Banking.Application.Dtos.CustomerResponse;
import Core.Banking.Application.Dtos.CustomerUpdateRequest;
import Core.Banking.Application.Models.Customer;
import Core.Banking.Application.Services.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerResponse> create(@RequestBody @Valid CustomerCreateRequest request) {
        CustomerResponse response = customerService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> update(@PathVariable Long id, @RequestBody @Valid CustomerUpdateRequest request) {
        CustomerResponse response = customerService.update(id, request);
        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        customerService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<CustomerResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getById(id));
    }

    @GetMapping("/number/{customerNumber}")
    public ResponseEntity<CustomerInformationResponse> getByCustomerNumber(
            @PathVariable String customerNumber
    ) {
        return ResponseEntity.ok(customerService.getByCustomerNumber(customerNumber));
    }

    @GetMapping
    public ResponseEntity<Page<CustomerResponse>> getAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(
                customerService.getAll(page, size, sortBy, direction)
        );
    }
}