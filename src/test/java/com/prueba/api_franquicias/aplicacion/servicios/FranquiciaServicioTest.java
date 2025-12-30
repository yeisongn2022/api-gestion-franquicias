package com.prueba.api_franquicias.aplicacion.servicios;

import com.prueba.api_franquicias.aplicacion.servicio.FranquiciaServicio;
import com.prueba.api_franquicias.dominio.modelo.Franquicia;
import com.prueba.api_franquicias.dominio.repositorio.FranquiciaRepositorio;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FranquiciaServicioTest {

    @Mock
    private FranquiciaRepositorio repositorio;

    @InjectMocks
    private FranquiciaServicio servicio;

    @Test
    @DisplayName("Debe guardar una franquicia exitosamente")
    void crearFranquiciaTest() {
        // Preparación
        Franquicia franquicia = new Franquicia();
        franquicia.setNombre("Franquicia de Prueba");

        when(repositorio.save(any(Franquicia.class))).thenReturn(Mono.just(franquicia));

        // Ejecución
        Mono<Franquicia> resultado = servicio.crearFranquicia(franquicia);

        // Verificación (Uso de StepVerifier para flujos reactivos)
        StepVerifier.create(resultado)
                .expectNextMatches(f -> f.getNombre().equals("Franquicia de Prueba"))
                .verifyComplete();
    }
}
