package pl.vistula.crud.customer;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pl.vistula.crud.error.BadRequestException;
import pl.vistula.crud.error.NotFoundException;

/**
 * Business logic for customers. Used by both the REST API and the web GUI,
 * so both operate on the same application data.
 */
@Service
@Transactional
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<CustomerResponse> findAll(String name) {
        List<Customer> customers = (name == null || name.isBlank())
                ? repository.findAll()
                : repository.searchByName(name.trim());
        return customers.stream().map(CustomerResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public CustomerResponse findById(Long id) {
        return CustomerResponse.from(getOrThrow(id));
    }

    public CustomerResponse create(CustomerRequest request) {
        String email = normaliseEmail(request.email());
        if (repository.existsByEmailIgnoreCase(email)) {
            throw new BadRequestException("A customer with email " + email + " already exists");
        }
        Customer saved = repository.save(new Customer(
                request.firstName().trim(), request.lastName().trim(), email));
        return CustomerResponse.from(saved);
    }

    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = getOrThrow(id);
        String email = normaliseEmail(request.email());
        if (repository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new BadRequestException("A customer with email " + email + " already exists");
        }
        customer.setFirstName(request.firstName().trim());
        customer.setLastName(request.lastName().trim());
        customer.setEmail(email);
        return CustomerResponse.from(customer);
    }

    public void delete(Long id) {
        repository.delete(getOrThrow(id));
    }

    private Customer getOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Customer with id " + id + " not found"));
    }

    private static String normaliseEmail(String email) {
        return email.trim().toLowerCase();
    }
}
