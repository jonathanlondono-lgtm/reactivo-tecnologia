package com.reactivo.tecnology.infraestructure.in.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterTechnologyRequest {
    @NotBlank(message = "Name cannot be null or empty")
    @Size(max = 50, message = "Name cannot exceed 50 characters")
    private String name;

    @NotBlank(message = "Description cannot be null or empty")
    @Size(max = 90, message = "Description cannot exceed 90 characters")
    private String description;
}