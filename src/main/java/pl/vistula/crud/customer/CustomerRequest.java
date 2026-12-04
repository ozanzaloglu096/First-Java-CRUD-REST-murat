package pl.vistula.crud.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * JSON body of POST /api/customers and PUT /api/customers/{id}.
 * Invalid data is rejected with 400 Bad Request.
 */
public record CustomerRequest(
        @NotBlank(message = "firstName is required")
        @Size(max = 50, message = "firstName must be at most 50 characters")
        String firstName,

        @NotBlank(message = "lastName is required")
        @Size(max = 50, message = "lastName must be at most 50 characters")
        String lastName,

        @NotBlank(message = "email is required")
        @Email(message = "email must be a valid e-mail address")
        @Size(max = 100, message = "email must be at most 100 characters")
        String email) {
}
