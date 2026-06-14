package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record CourseResponse(
        Long id, String title, String description, String level,
        LocalDate createdDate, Long instructorId
) {}
