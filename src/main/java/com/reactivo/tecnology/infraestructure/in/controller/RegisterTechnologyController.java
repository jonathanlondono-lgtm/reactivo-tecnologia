package com.reactivo.tecnology.infraestructure.in.controller;

import com.reactivo.tecnology.application.port.in.RegisterTechnologyUseCase;
import com.reactivo.tecnology.infraestructure.in.dto.request.RegisterTechnologyRequest;
import com.reactivo.tecnology.infraestructure.in.dto.response.RegisterTechnologyResponse;
import com.reactivo.tecnology.infraestructure.in.mapper.RegisterTechnologyMapper;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@Tag(name = "Technologies", description = "Operations related to technologies")
@RestController
@RequestMapping("/api")
public class RegisterTechnologyController {

    private final RegisterTechnologyUseCase registerTechnologyUseCase;

    public RegisterTechnologyController(RegisterTechnologyUseCase registerTechnologyUseCase) {
        this.registerTechnologyUseCase = registerTechnologyUseCase;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<RegisterTechnologyResponse> registerTechnology(
            @Valid @RequestBody RegisterTechnologyRequest request) {
        return registerTechnologyUseCase.register(request.getName(), request.getDescription())
                .map(RegisterTechnologyMapper::toResponse);
    }
}
