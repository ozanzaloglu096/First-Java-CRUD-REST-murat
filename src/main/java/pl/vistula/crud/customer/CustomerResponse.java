package pl.vistula.crud.customer;

/**
 * JSON representation of a customer returned by the API.
 */
public record CustomerResponse(Long id, String firstName, String lastName, String email) {

    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail());
    }
}
