package com.prueba.api_franquicias.dominio.repositorio;

import com.prueba.api_franquicias.dominio.modelo.Franquicia;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FranquiciaRepositorio extends ReactiveMongoRepository<Franquicia, String> {
    // Al heredar de ReactiveMongoRepository, ya tenemos métodos como save(),
    // findById(), delete() de forma asíncrona (Reactiva).
}
