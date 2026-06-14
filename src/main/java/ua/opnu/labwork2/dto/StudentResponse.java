package ua.opnu.labwork2.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record StudentResponse(
        Long id, String firstName, String lastName, String email, LocalDate registrationDate
) {}
