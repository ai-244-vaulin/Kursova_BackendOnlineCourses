package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record ModuleCreateRequest(
        @NotBlank @Size(min = 3, max = 150) String title,
        @NotBlank @Size(min = 10, max = 1000) String description,
        @NotNull @Positive Integer orderIndex,
        @NotNull @Positive Long courseId
) {}
