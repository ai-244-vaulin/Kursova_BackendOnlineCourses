package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record CourseUpdateRequest(
        @NotBlank @Size(min = 3, max = 150) String title,
        @NotBlank @Size(min = 20, max = 2000) String description,
        @NotNull @Pattern(regexp = "^(BEGINNER|INTERMEDIATE|ADVANCED)$") String level,
        @PastOrPresent LocalDate createdDate,
        @NotNull @Positive Long instructorId
) {}
