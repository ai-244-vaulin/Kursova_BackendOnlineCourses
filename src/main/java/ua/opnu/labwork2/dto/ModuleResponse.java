package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record ModuleResponse(
        Long id, String title, String description, Integer orderIndex, Long courseId
) {}
