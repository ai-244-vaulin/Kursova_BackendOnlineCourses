package ua.opnu.labwork2;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Дані для створення нового викладача")
public record InstructorCreateRequest(
        @Schema(description = "Ім'я викладача", example = "Дмитро", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 2, max = 50) String firstName,

        @Schema(description = "Прізвище викладача", example = "Коваленко", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 2, max = 50) String lastName,

        @Schema(description = "Електронна пошта", example = "kovalenko@gamail.com", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Email @Size(max = 100) String email,

        @Schema(description = "Спеціалізація", example = "Комьптютерні Науки", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank @Size(min = 3, max = 100) String specialization
) {}