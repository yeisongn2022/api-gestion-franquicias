package com.prueba.api_franquicias.aplicacion.servicio;

import com.prueba.api_franquicias.dominio.modelo.*;
import com.prueba.api_franquicias.dominio.repositorio.FranquiciaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import java.util.Comparator;
import java.util.UUID;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FranquiciaServicio {

    @Autowired
    private FranquiciaRepositorio repositorio;

    // 2. Agregar una nueva franquicia
    public Mono<Franquicia> crearFranquicia(Franquicia franquicia) {
        return repositorio.save(franquicia);
    }

    // 3. Agregar una nueva sucursal
    public Mono<Franquicia> agregarSucursal(String franquiciaId, Sucursal sucursal) {
        return repositorio.findById(franquiciaId)
                .flatMap(f -> {
                    if (sucursal.getId() == null) sucursal.setId(UUID.randomUUID().toString());
                    f.getSucursales().add(sucursal);
                    return repositorio.save(f);
                });
    }

    // 4. Agregar un nuevo producto a la sucursal
    public Mono<Franquicia> agregarProducto(String franquiciaId, String sucursalId, Producto producto) {
        return repositorio.findById(franquiciaId)
                .flatMap(f -> {
                    f.getSucursales().stream()
                            .filter(s -> s.getId().equals(sucursalId))
                            .findFirst()
                            .ifPresent(s -> s.getProductos().add(producto));
                    return repositorio.save(f);
                });
    }

    // 5. Eliminar un producto
    public Mono<Franquicia> eliminarProducto(String franquiciaId, String sucursalId, String nombreProducto) {
        return repositorio.findById(franquiciaId)
                .flatMap(f -> {
                    f.getSucursales().stream()
                            .filter(s -> s.getId().equals(sucursalId))
                            .findFirst()
                            .ifPresent(s -> s.getProductos().removeIf(p -> p.getNombre().equals(nombreProducto)));
                    return repositorio.save(f);
                });
    }

    // 6. Modificar stock
    public Mono<Franquicia> modificarStock(String franquiciaId, String sucursalId, String nombreProducto, int nuevoStock) {
        return repositorio.findById(franquiciaId)
                .flatMap(f -> {
                    f.getSucursales().stream()
                            .filter(s -> s.getId().equals(sucursalId))
                            .findFirst()
                            .ifPresent(s -> s.getProductos().stream()
                                    .filter(p -> p.getNombre().equals(nombreProducto))
                                    .findFirst()
                                    .ifPresent(p -> p.setStock(nuevoStock)));
                    return repositorio.save(f);
                });
    }
//    public Mono<Franquicia> modificarStock(String franquiciaId, String sucursalId, String nombreProducto, int nuevoStock) {
//        return repositorio.findById(franquiciaId)
//                .flatMap(f -> {
//                    f.getSucursales().stream()
//                            .filter(s -> s.getId().equals(sucursalId))
//                            .findFirst()
//                            .flatMap(s -> s.getProductos().stream()
//                                    .filter(p -> p.getNombre().equals(nombreProducto))
//                                    .findFirst())
//                            .ifPresent(p -> p.setStock(nuevoStock));
//                    return repositorio.save(f);
//                });
//    }

    // 7. Producto con más stock por sucursal
    public Mono<List<Map<String, Object>>> obtenerMaximoStockPorSucursal(String franquiciaId) {
        return repositorio.findById(franquiciaId)
                .map(f -> f.getSucursales().stream()
                        .map(s -> {
                            Producto pMax = s.getProductos().stream()
                                    .max(Comparator.comparingInt(Producto::getStock))
                                    .orElse(new Producto("Sin productos", 0));

                            Map<String, Object> resultado = new HashMap<>();
                            resultado.put("sucursal", s.getNombre());
                            resultado.put("productoEstrella", pMax.getNombre());
                            resultado.put("stock", pMax.getStock());
                            return resultado;
                        }).collect(Collectors.toList())
                );
    }

    // PUNTOS EXTRA: Actualización de nombres
    public Mono<Franquicia> actualizarNombreFranquicia(String id, String nuevoNombre) {
        return repositorio.findById(id).flatMap(f -> {
            f.setNombre(nuevoNombre);
            return repositorio.save(f);
        });
    }

    public Mono<Franquicia> actualizarNombreSucursal(String franquiciaId, String sucursalId, String nuevoNombre) {
        return repositorio.findById(franquiciaId).flatMap(f -> {
            f.getSucursales().stream()
                    .filter(s -> s.getId().equals(sucursalId))
                    .findFirst()
                    .ifPresent(s -> s.setNombre(nuevoNombre));
            return repositorio.save(f);
        });
    }

    public Mono<Franquicia> actualizarNombreProducto(String franquiciaId, String sucursalId, String nombreOriginal, String nuevoNombre) {
        return repositorio.findById(franquiciaId).flatMap(f -> {
            f.getSucursales().stream()
                    .filter(s -> s.getId().equals(sucursalId))
                    .findFirst()
                    .ifPresent(s -> s.getProductos().stream()
                            .filter(p -> p.getNombre().equals(nombreOriginal))
                            .findFirst()
                            .ifPresent(p -> p.setNombre(nuevoNombre)));
            return repositorio.save(f);
        });
    }
}
