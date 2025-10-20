package com.reactivo.tecnology.infraestructure.in.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.reactivo.tecnology.application.port.in.RegisterTechnologyUseCase;
import com.reactivo.tecnology.domain.model.Technology;
import com.reactivo.tecnology.domain.utils.ErrorMessages;
import com.reactivo.tecnology.infraestructure.in.dto.request.RegisterTechnologyRequest;
import com.reactivo.tecnology.infraestructure.in.exception.GlobalExceptionHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RegisterTechnologyControllerTest {

    @Mock
    RegisterTechnologyUseCase registerTechnologyUseCase;

    WebTestClient webTestClient;
    ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        RegisterTechnologyController controller = new RegisterTechnologyController(registerTechnologyUseCase);
        webTestClient = WebTestClient.bindToController(controller)
                .controllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void register_returns201_andResponseBody_onSuccess() throws Exception {
        Technology tech = Technology.fromPersistence("id-123", "React", "UI library");
        when(registerTechnologyUseCase.register(anyString(), anyString())).thenReturn(Mono.just(tech));

        RegisterTechnologyRequest req = new RegisterTechnologyRequest("React", "UI library");

        webTestClient.post()
                .uri("/api")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(req)
                .exchange()
                .expectStatus().isCreated()
                .expectHeader().contentType(MediaType.APPLICATION_JSON)
                .expectBody()
                .jsonPath("$.id").isEqualTo("id-123")
                .jsonPath("$.name").isEqualTo("React")
                .jsonPath("$.description").isEqualTo("UI library");
    }

    @Test
    void register_returns409_whenNameAlreadyExists() throws Exception {
        when(registerTechnologyUseCase.register(anyString(), anyString()))
                .thenReturn(Mono.error(new com.reactivo.tecnology.domain.exceptions.NameAlreadyExistsException(ErrorMessages.NAME_ALREADY_EXISTS)));

        RegisterTechnologyRequest req = new RegisterTechnologyRequest("React", "UI library");

        webTestClient.post()
                .uri("/api")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(req)
                .exchange()
                .expectStatus().isEqualTo(409)
                .expectBody()
                .jsonPath("$.status").isEqualTo(409)
                .jsonPath("$.message").isEqualTo(ErrorMessages.NAME_ALREADY_EXISTS)
                .jsonPath("$.error").isEqualTo("Technology name already exists");
    }
}

