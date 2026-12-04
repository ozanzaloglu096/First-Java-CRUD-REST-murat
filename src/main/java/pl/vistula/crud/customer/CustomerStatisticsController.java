package pl.vistula.crud.customer;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * GET /api/customers/statistics
 * Contributed by Ozan Zaloglu (79789) via Pull Request.
 * totalCustomers is counted from the database on every request (not hardcoded).
 */
@RestController
public class CustomerStatisticsController {

    private static final String CONTRIBUTOR_STUDENT_ID = "79789";

    private final CustomerRepository repository;

    public CustomerStatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/customers/statistics")
    public Map<String, Object> statistics() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("totalCustomers", repository.count());
        body.put("contributorStudentId", CONTRIBUTOR_STUDENT_ID);
        return body;
    }
}
