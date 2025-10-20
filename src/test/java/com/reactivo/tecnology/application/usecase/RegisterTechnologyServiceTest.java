package com.reactivo.tecnology.application.usecase;

import com.reactivo.tecnology.application.port.out.TechnologyRepository;
import com.reactivo.tecnology.domain.exceptions.NameAlreadyExistsException;
import com.reactivo.tecnology.domain.model.Technology;
import com.reactivo.tecnology.domain.utils.ErrorMessages;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegisterTechnologyServiceTest {

    @Mock
    TechnologyRepository technologyRepository;

    @InjectMocks
    RegisterTechnologyService service;

    @Test
    void whenNameExists_thenEmitNameAlreadyExistsException() {
        when(technologyRepository.existsByName("Java")).thenReturn(Mono.just(true));

        StepVerifier.create(service.register("Java", "Framework"))
                .expectErrorMatches(throwable ->
                        throwable instanceof NameAlreadyExistsException &&
                                ErrorMessages.NAME_ALREADY_EXISTS.equals(throwable.getMessage()))
                .verify();

        verify(technologyRepository, times(1)).existsByName("Java");
        verify(technologyRepository, never()).save(any());
    }

    @Test
    void whenNameNotExists_thenSaveAndReturnTechnology() {
        when(technologyRepository.existsByName("Kotlin")).thenReturn(Mono.just(false));
        when(technologyRepository.save(any(Technology.class))).thenAnswer(inv -> Mono.just(inv.getArgument(0)));

        StepVerifier.create(service.register("Kotlin", "Lenguaje"))
                .assertNext(tech -> {
                    assertEquals("Kotlin", tech.getName());
                    assertEquals("Lenguaje", tech.getDescription());
                    assertNotNull(tech.getId());
                })
                .verifyComplete();

        verify(technologyRepository, times(1)).existsByName("Kotlin");
        ArgumentCaptor<Technology> captor = ArgumentCaptor.forClass(Technology.class);
        verify(technologyRepository, times(1)).save(captor.capture());
        Technology saved = captor.getValue();
        assertEquals("Kotlin", saved.getName());
        assertEquals("Lenguaje", saved.getDescription());
        assertNotNull(saved.getId());
    }

    @Test
    void whenNameIsNull_thenEmitNameInvalidException() {
        // even if repository returns false, domain validation will fail when creating Technology
        when(technologyRepository.existsByName(null)).thenReturn(Mono.just(false));

        StepVerifier.create(service.register(null, "Some description"))
                .expectErrorMatches(throwable -> throwable instanceof com.reactivo.tecnology.domain.exceptions.NameInvalidException &&
                        com.reactivo.tecnology.domain.utils.ErrorMessages.NAME_NULL_OR_EMPTY.equals(throwable.getMessage()))
                .verify();

        verify(technologyRepository, times(1)).existsByName(null);
        verify(technologyRepository, never()).save(any());
    }

    @Test
    void whenDescriptionIsNull_thenEmitDescriptionInvalidException() {
        when(technologyRepository.existsByName("Go")).thenReturn(Mono.just(false));

        StepVerifier.create(service.register("Go", null))
                .expectErrorMatches(throwable -> throwable instanceof com.reactivo.tecnology.domain.exceptions.DescriptionInvalidException &&
                        com.reactivo.tecnology.domain.utils.ErrorMessages.DESCRIPTION_NULL_OR_EMPTY.equals(throwable.getMessage()))
                .verify();

        verify(technologyRepository, times(1)).existsByName("Go");
        verify(technologyRepository, never()).save(any());
    }

}
