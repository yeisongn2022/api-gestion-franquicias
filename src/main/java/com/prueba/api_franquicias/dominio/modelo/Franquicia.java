package com.prueba.api_franquicias.dominio.modelo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Data
@Document(collection = "franquicias") // Indica que esto es una "tabla" (colección) en Mongo
public class Franquicia {
    @Id
    private String id; // ID único generado por MongoDB
    private String nombre;
    private List<Sucursal> sucursales = new ArrayList<>();
}
