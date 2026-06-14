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

@Tag(name = "Модулі курсу", description = "Управління навчальними модулями в межах курсів")
@RestController
public class ModuleController {

    private final ModuleService moduleService;
    private final CourseService courseService;

    public ModuleController(ModuleService moduleService, CourseService courseService) {
        this.moduleService = moduleService;
        this.courseService = courseService;
    }

    @Operation(summary = "Створити модуль")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Модуль створено"),
            @ApiResponse(responseCode = "409", description = "Модуль з таким порядковим номером вже є в курсі", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    @PostMapping("/modules")
    public ResponseEntity<ModuleResponse> createModule(@Valid @RequestBody ModuleCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(moduleService.create(request));
    }

    @Operation(summary = "Отримати всі модулі")
    @GetMapping("/modules")
    public ResponseEntity<List<ModuleResponse>> getModules() {
        return ResponseEntity.ok(moduleService.findAll());
    }

    @Operation(summary = "Отримати модуль за ID")
    @GetMapping("/modules/{id}")
    public ResponseEntity<ModuleResponse> getModule(@PathVariable("id") Long id) {
        return ResponseEntity.ok(moduleService.findById(id));
    }

    @Operation(summary = "Оновити модуль")
    @PutMapping("/modules/{id}")
    public ResponseEntity<ModuleResponse> updateModule(@PathVariable("id") Long id, @Valid @RequestBody ModuleUpdateRequest request) {
        return ResponseEntity.ok(moduleService.update(id, request));
    }

    @Operation(summary = "Видалити модуль")
    @DeleteMapping("/modules/{id}")
    public ResponseEntity<Void> deleteModule(@PathVariable("id") Long id) {
        moduleService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Прив'язати модуль до курсу")
    @PostMapping("/courses/{id}/modules/{moduleId}")
    public ResponseEntity<CourseResponse> addModuleToCourse(@PathVariable("id") Long id, @PathVariable("moduleId") Long moduleId) {
        return ResponseEntity.ok(courseService.addModuleToCourse(id, moduleId));
    }

    @Operation(summary = "Відв'язати модуль від курсу")
    @DeleteMapping("/courses/{id}/modules/{moduleId}")
    public ResponseEntity<Void> removeModuleFromCourse(@PathVariable("id") Long id, @PathVariable("moduleId") Long moduleId) {
        courseService.removeModuleFromCourse(id, moduleId);
        return ResponseEntity.noContent().build();
    }
}