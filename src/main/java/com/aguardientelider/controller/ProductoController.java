package com.aguardientelider.controller;

import com.aguardientelider.model.Producto;
import com.aguardientelider.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos() {
        List<Producto> productos = productoService.listarTodos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerProducto(@PathVariable Long id) {
        return productoService.listarTodos().stream()
                .filter(producto -> producto.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/presentacion/{presentacion}")
    public ResponseEntity<Producto> obtenerPorPresentacion(@PathVariable String presentacion) {
        Optional<Producto> producto = productoService.findByPresentacion(presentacion);
        return producto.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}