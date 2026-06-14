package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;

public record InstructorUpdateRequest(
        @NotBlank @Size(min = 2, max = 50) String firstName,
        @NotBlank @Size(min = 2, max = 50) String lastName,
        @NotBlank @Email @Size(max = 100) String email,
        @NotBlank @Size(min = 3, max = 100) String specialization
) {}
