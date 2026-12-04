package pl.vistula.crud.info;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * GET /api/info - public application information (no authentication).
 */
@RestController
public class InfoController {

    private final AppInfo info;

    public InfoController(@Value("${app.student-id}") String studentId,
                          @Value("${app.name}") String applicationName,
                          @Value("${app.version}") String version) {
        this.info = new AppInfo(studentId, applicationName, version);
    }

    @GetMapping("/api/info")
    public AppInfo info() {
        return info;
    }

    public record AppInfo(String studentId, String applicationName, String version) {
    }
}
