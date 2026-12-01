package tv.codely.apps.mooc.backend.controller.enrollments;

import java.util.HashMap;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import tv.codely.mooc.enrollments.application.search.SearchStudentEnrollments;
import tv.codely.shared.domain.DomainError;
import tv.codely.shared.domain.bus.command.CommandBus;
import tv.codely.shared.domain.bus.query.QueryBus;
import tv.codely.shared.infrastructure.spring.ApiController;

import tv.codely.mooc.enrollments.domain.Enrollment;

@RestController
public final class StudentEnrollmentsGetController extends ApiController {

    private final SearchStudentEnrollments searcher;

    public StudentEnrollmentsGetController(
        QueryBus queryBus,
        CommandBus commandBus,
        SearchStudentEnrollments searcher
    ) {
        super(queryBus, commandBus);
        this.searcher = searcher;
    }

    @GetMapping("/students/{id}/enrollments")
    public ResponseEntity<List<HashMap<String, String>>> index(@PathVariable String id) {
        List<HashMap<String, String>> body = searcher.search(id).stream()
            .map(this::toResponse)
            .toList();

        return ResponseEntity.ok(body);
    }

    private HashMap<String, String> toResponse(Enrollment enrollment) {
        HashMap<String, String> response = new HashMap<>();
        response.put("id", enrollment.id());
        response.put("studentId", enrollment.studentId());
        response.put("courseId", enrollment.courseId().value());
        return response;
    }

    @Override
    public HashMap<Class<? extends DomainError>, HttpStatus> errorMapping() {
        return new HashMap<>();
    }
}