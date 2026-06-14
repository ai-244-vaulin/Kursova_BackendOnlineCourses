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

@Tag(name = "Курси", description = "Управління навчальними курсами")
@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @Operation(summary = "Створити новий курс", description = "Створює курс та прив'язує його до існуючого викладача")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Курс успішно створено", content = @Content(schema = @Schema(implementation = CourseResponse.class))),
            @ApiResponse(responseCode = "400", description = "Неправильні дані для курсу", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Вказаного викладача не існує", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<CourseResponse> createCourse(@Valid @RequestBody CourseCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.create(request));
    }

    @Operation(summary = "Отримати всі курси")
    @ApiResponse(responseCode = "200", description = "Список курсів отримано")
    @GetMapping
    public ResponseEntity<List<CourseResponse>> getCourses() {
        return ResponseEntity.ok(courseService.findAll());
    }

    @Operation(summary = "Отримати курс за ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Курс знайдено"),
            @ApiResponse(responseCode = "404", description = "Курс не знайдено", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getCourse(@PathVariable("id") Long id) {
        return ResponseEntity.ok(courseService.findById(id));
    }

    @Operation(summary = "Оновити курс")
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponse> updateCourse(@PathVariable("id") Long id, @Valid @RequestBody CourseUpdateRequest request) {
        return ResponseEntity.ok(courseService.update(id, request));
    }

    @Operation(summary = "Видалити курс")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable("id") Long id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Курси за викладачем")
    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<List<CourseResponse>> getCoursesByInstructor(@PathVariable("instructorId") Long instructorId) {
        return ResponseEntity.ok(courseService.findByInstructorId(instructorId));
    }

    @Operation(summary = "Отримати модулі курсу")
    @GetMapping("/{id}/modules")
    public ResponseEntity<List<ModuleResponse>> getCourseModules(@PathVariable("id") Long id) {
        return ResponseEntity.ok(courseService.getCourseModules(id));
    }

    @Operation(summary = "Отримати студентів курсу")
    @GetMapping("/{id}/students")
    public ResponseEntity<List<StudentResponse>> getCourseStudents(@PathVariable("id") Long id) {
        return ResponseEntity.ok(courseService.getCourseStudents(id));
    }
}