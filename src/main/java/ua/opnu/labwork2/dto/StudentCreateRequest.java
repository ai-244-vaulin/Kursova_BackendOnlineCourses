package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record StudentCreateRequest(
        @NotBlank @Size(min = 2, max = 50) String firstName,
        @NotBlank @Size(min = 2, max = 50) String lastName,
        @NotBlank @Email @Size(max = 100) String email,
        @PastOrPresent LocalDate registrationDate
) {}
