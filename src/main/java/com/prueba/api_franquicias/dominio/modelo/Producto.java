package com.prueba.api_franquicias.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Genera Getters, Setters, toString, etc (Gracias a Lombok)
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
    private String nombre;
    private int stock;
}
