package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record EnrollmentCreateRequest(
        @NotNull @Positive Long studentId,
        @NotNull @Positive Long courseId,
        @PastOrPresent LocalDate enrollmentDate,
        LocalDate completionDate,
        @Min(0) @Max(100) Integer progress
) {}
