package com.prueba.api_franquicias.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Sucursal {
    private String id; // Usaremos un UUID para identificarla dentro de la lista
    private String nombre;
    private List<Producto> productos = new ArrayList<>();
}
