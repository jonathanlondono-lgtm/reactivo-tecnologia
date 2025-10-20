package com.reactivo.tecnology.application.port.in;

import com.reactivo.tecnology.domain.model.Technology;
import reactor.core.publisher.Mono;

public interface RegisterTechnologyUseCase {
    Mono<Technology> register(String name, String description);
}