package com.prueba.api_franquicias.infraestructura.controlador;

import com.prueba.api_franquicias.aplicacion.servicio.FranquiciaServicio;
import com.prueba.api_franquicias.dominio.modelo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/franquicias") // Ruta base para todos los endpoints
public class FranquiciaControlador {

    @Autowired
    private FranquiciaServicio servicio;

    // 2. Crear nueva franquicia
    @PostMapping
    public Mono<Franquicia> crearFranquicia(@RequestBody Franquicia franquicia) {
        return servicio.crearFranquicia(franquicia);
    }

    // 3. Agregar sucursal a una franquicia
    @PostMapping("/{franquiciaId}/sucursales")
    public Mono<Franquicia> agregarSucursal(@PathVariable String franquiciaId, @RequestBody Sucursal sucursal) {
        return servicio.agregarSucursal(franquiciaId, sucursal);
    }

    // 4. Agregar producto a una sucursal
    @PostMapping("/{franquiciaId}/sucursales/{sucursalId}/productos")
    public Mono<Franquicia> agregarProducto(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @RequestBody Producto producto) {
        return servicio.agregarProducto(franquiciaId, sucursalId, producto);
    }

    // 5. Eliminar producto
    @DeleteMapping("/{franquiciaId}/sucursales/{sucursalId}/productos/{nombreProducto}")
    public Mono<Franquicia> eliminarProducto(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @PathVariable String nombreProducto) {
        return servicio.eliminarProducto(franquiciaId, sucursalId, nombreProducto);
    }

    // 6. Modificar stock
    @PatchMapping("/{franquiciaId}/sucursales/{sucursalId}/productos/{nombreProducto}/stock")
    public Mono<Franquicia> modificarStock(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @PathVariable String nombreProducto,
            @RequestParam int nuevoStock) {
        return servicio.modificarStock(franquiciaId, sucursalId, nombreProducto, nuevoStock);
    }

    // 7. Producto con más stock (Punto clave)
    @GetMapping("/{franquiciaId}/productos/max-stock")
    public Mono<List<Map<String, Object>>> obtenerMaximoStockPorSucursal(@PathVariable String franquiciaId) {
        return servicio.obtenerMaximoStockPorSucursal(franquiciaId);
    }

    // PLUS: Actualizar nombres (Franquicia, Sucursal, Producto)
    @PatchMapping("/{id}/nombre")
    public Mono<Franquicia> actualizarNombreFranquicia(@PathVariable String id, @RequestParam String nuevoNombre) {
        return servicio.actualizarNombreFranquicia(id, nuevoNombre);
    }

    @PatchMapping("/{franquiciaId}/sucursales/{sucursalId}/nombre")
    public Mono<Franquicia> actualizarNombreSucursal(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @RequestParam String nuevoNombre) {
        return servicio.actualizarNombreSucursal(franquiciaId, sucursalId, nuevoNombre);
    }

    @PatchMapping("/{franquiciaId}/sucursales/{sucursalId}/productos/{nombreOriginal}/nombre")
    public Mono<Franquicia> actualizarNombreProducto(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @PathVariable String nombreOriginal,
            @RequestParam String nuevoNombre) {
        return servicio.actualizarNombreProducto(franquiciaId, sucursalId, nombreOriginal, nuevoNombre);
    }
}
