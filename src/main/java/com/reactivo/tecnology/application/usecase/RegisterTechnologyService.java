package com.reactivo.tecnology.application.usecase;

import com.reactivo.tecnology.application.port.in.RegisterTechnologyUseCase;
import com.reactivo.tecnology.application.port.out.TechnologyRepository;
import com.reactivo.tecnology.domain.exceptions.NameAlreadyExistsException;
import com.reactivo.tecnology.domain.model.Technology;
import com.reactivo.tecnology.domain.utils.ErrorMessages;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class RegisterTechnologyService implements RegisterTechnologyUseCase {
    private final TechnologyRepository technologyRepository;

    public RegisterTechnologyService(TechnologyRepository technologyRepository) {
        this.technologyRepository = technologyRepository;
    }

    @Override
    public Mono<Technology> register(String name, String description) {
        return technologyRepository.existsByName(name)
            .flatMap(exists -> {
                if (exists) {
                    return Mono.error(new  NameAlreadyExistsException(ErrorMessages.NAME_ALREADY_EXISTS));
                }
                Technology technology = Technology.create(name, description);
                return technologyRepository.save(technology);
            });
    }
}
