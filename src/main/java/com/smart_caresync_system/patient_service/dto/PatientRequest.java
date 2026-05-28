package com.smart_caresync_system.patient_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientRequest {
    @Schema(
    )
    @NotBlank(message = "{name.required}")
    private String name;
    @NotBlank(message = "{surname.required}")
    private String surname;

    @Size(min = 16, max = 16, message = "{ssn.invalid}")
    @Pattern(regexp = "^[A-Z]{6}\\d{2}[A-EHLMPR-T]{1}\\d{2}[A-Z]{1}\\d{3}[A-Z]{1}$", message = "{ssn.invalid}")
    private String ssn;

    @NotBlank(message = "{email.required}")
    @Email(message = "{email.invalid}")
    private String email;

    private String phoneNumber;

    private String address;

    private String city;

    private LocalDate dateOfBirth;
}
