package ua.opnu.labwork2.dto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Дані викладача що повертаються сервером")
public record InstructorResponse(
        @Schema(description = "ID викладача", example = "1") Long id,
        @Schema(description = "Ім'я", example = "Дмитро") String firstName,
        @Schema(description = "Прізвище", example = "Коваленко") String lastName,
        @Schema(description = "Електронна пошта", example = "kovalenko@gmail.com") String email,
        @Schema(description = "Спеціалізація", example = "Компьютерні Науки") String specialization
) {}