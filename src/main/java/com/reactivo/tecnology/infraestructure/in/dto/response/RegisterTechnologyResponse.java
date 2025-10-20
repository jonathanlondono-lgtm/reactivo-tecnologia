package com.reactivo.tecnology.infraestructure.in.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterTechnologyResponse {
    private String id;
    private String name;
    private String description;
}


