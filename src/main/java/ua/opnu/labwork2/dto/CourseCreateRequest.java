package ua.opnu.labwork2.dto;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

@Schema(description = "Дані для створення нового курсу")
public record CourseCreateRequest(
        @Schema(description = "Назва курсу", example = "Основи Spring Boot", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 3, max = 150) String title,

        @Schema(description = "Опис курсу", example = "Детальний курс по створенню REST API на базі Spring Boot 3", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 20, max = 2000) String description,

        @Schema(description = "Рівень складності (BEGINNER, INTERMEDIATE, ADVANCED)", example = "INTERMEDIATE", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull @Pattern(regexp = "^(BEGINNER|INTERMEDIATE|ADVANCED)$") String level,

        @Schema(description = "Дата створення курсу", example = "2026-05-28")
        @PastOrPresent LocalDate createdDate,

        @Schema(description = "ID викладача що веде курс", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull @Positive Long instructorId
) {}