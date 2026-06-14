package ua.opnu.labwork2;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.*;

import java.util.List;

@Tag(name = "Зарахування (Enrollments)", description = "Управління підписками студентів на курси та їх прогресом")
@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @Operation(summary = "Зарахувати студента на курс")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Успішне зарахування"),
            @ApiResponse(responseCode = "404", description = "Студента або курс не знайдено", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Студент вже підписаний на цей курс", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<EnrollmentResponse> createEnrollment(@Valid @RequestBody EnrollmentCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollmentService.create(request));
    }

    @Operation(summary = "Отримати всі зарахування")
    @GetMapping
    public ResponseEntity<List<EnrollmentResponse>> getEnrollments() {
        return ResponseEntity.ok(enrollmentService.findAll());
    }

    @Operation(summary = "Деталі зарахування за ID")
    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponse> getEnrollment(@PathVariable("id") Long id) {
        return ResponseEntity.ok(enrollmentService.findById(id));
    }

    @Operation(summary = "Оновити прогрес проходження курсу")
    @PutMapping("/{id}/progress")
    public ResponseEntity<EnrollmentResponse> updateProgress(@PathVariable("id") Long id, @Valid @RequestBody EnrollmentProgressUpdateRequest request) {
        return ResponseEntity.ok(enrollmentService.updateProgress(id, request));
    }

    @Operation(summary = "Скасувати зарахування")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(@PathVariable("id") Long id) {
        enrollmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}