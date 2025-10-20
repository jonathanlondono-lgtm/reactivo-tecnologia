package com.reactivo.tecnology.infraestructure.in.mapper;

import com.reactivo.tecnology.domain.model.Technology;
import com.reactivo.tecnology.infraestructure.in.dto.request.RegisterTechnologyRequest;
import com.reactivo.tecnology.infraestructure.in.dto.response.RegisterTechnologyResponse;

public final class RegisterTechnologyMapper {
    private RegisterTechnologyMapper() {}

    public static Technology toDomain(RegisterTechnologyRequest request) {
        if (request == null) return null;
        return Technology.create(request.getName(), request.getDescription());
    }

    public static RegisterTechnologyResponse toResponse(Technology technology) {
        if (technology == null) return null;
        return new RegisterTechnologyResponse(
                technology.getId(),
                technology.getName(),
                technology.getDescription()
        );
    }
}

