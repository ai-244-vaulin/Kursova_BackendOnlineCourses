package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record EnrollmentProgressUpdateRequest(
        @NotNull @Min(0) @Max(100) Integer progress
) {}
