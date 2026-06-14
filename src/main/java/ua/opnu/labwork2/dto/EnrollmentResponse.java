package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record EnrollmentResponse(
        Long id, Long studentId, Long courseId,
        LocalDate enrollmentDate, LocalDate completionDate, Integer progress
) {}
