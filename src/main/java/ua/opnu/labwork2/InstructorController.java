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

@Tag(name = "Викладачі", description = "Управління профілями викладачів та їхніми курсами")
@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;
    private final CourseService courseService;

    public InstructorController(InstructorService instructorService, CourseService courseService) {
        this.instructorService = instructorService;
        this.courseService = courseService;
    }

    @Operation(summary = "Створити нового викладача", description = "Додає нового викладача в систему. Email має бути унікальним.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Викладач успішно створений", content = @Content(schema = @Schema(implementation = InstructorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації даних", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Викладач з таким email вже існує", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<InstructorResponse> createInstructor(@Valid @RequestBody InstructorCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(instructorService.create(request));
    }

    @Operation(summary = "Отримати всіх викладачів", description = "Повертає список всіх викладачів зареєстрованих у системі")
    @ApiResponse(responseCode = "200", description = "Список успішно отримано")
    @GetMapping
    public ResponseEntity<List<InstructorResponse>> getInstructors() {
        return ResponseEntity.ok(instructorService.findAll());
    }

    @Operation(summary = "Отримати викладача за ID", description = "Шукає викладача за його унікальним ідентифікатором")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Викладача знайдено", content = @Content(schema = @Schema(implementation = InstructorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Викладача не знайдено", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<InstructorResponse> getInstructor(@PathVariable("id") Long id) {
        return ResponseEntity.ok(instructorService.findById(id));
    }

    @Operation(summary = "Оновити дані викладача", description = "Оновлює інформацію про існуючого викладача")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Дані успішно оновлено", content = @Content(schema = @Schema(implementation = InstructorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Викладача не знайдено", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public ResponseEntity<InstructorResponse> updateInstructor(@PathVariable("id") Long id, @Valid @RequestBody InstructorUpdateRequest request) {
        return ResponseEntity.ok(instructorService.update(id, request));
    }

    @Operation(summary = "Видалити викладача", description = "Видаляє викладача за його ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Викладачу успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Викладача не знайдено", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable("id") Long id) {
        instructorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Отримати курси викладача", description = "Повертає список всіх курсів, які веде конкретний викладач.")
    @ApiResponse(responseCode = "200", description = "Список курсів успішно отримано")
    @GetMapping("/{id}/courses")
    public ResponseEntity<List<CourseResponse>> getInstructorCourses(@PathVariable("id") Long id) {
        return ResponseEntity.ok(courseService.findByInstructorId(id));
    }
}