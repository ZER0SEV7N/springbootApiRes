package com.techstore.spring.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.techstore.spring.DTO.productoDTO;
import com.techstore.spring.services.productoServices;

@RestController
@RequestMapping("/api/productos")
public class productoController {

    private final productoServices service;

    public productoController(productoServices service) {
        this.service = service;
    }

    // 1. Obtener todos los productos
    @GetMapping
    public ResponseEntity<Map<String, Object>> listar() {
        List<productoDTO> productos = service.listar();
        return ResponseEntity.ok(Map.of(
            "success", true,
            "message", "Lista de productos obtenida",
            "data", productos
        ));
    }

    // 2. Obtener un producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> buscar(@PathVariable Long id) {
        productoDTO producto = service.buscar(id);
        
        if(producto == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "success", false,
                "message", "Producto no encontrado",
                "data", null
            ));
        }

        return ResponseEntity.ok(Map.of(
            "success", true,
            "message", "Producto encontrado",
            "data", producto
        ));
    }

    // 3. Crear un nuevo producto
    @PostMapping
    public ResponseEntity<Map<String, Object>> guardar(@RequestBody productoDTO producto) {
        try {
            productoDTO nuevoProducto = service.guardar(producto);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "success", true,
                "message", "Producto creado exitosamente",
                "data", nuevoProducto
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "success", false,
                "message", e.getMessage(),
                "data", null
            ));
        }
    }

    // 4. Actualizar un producto existente
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> actualizar(@PathVariable Long id, @RequestBody productoDTO producto) {
        try {
            // Aseguramos que el ID de la URL sea el mismo que el del objeto
            producto.setId(id);
            productoDTO actualizado = service.guardar(producto); 
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Producto actualizado correctamente",
                "data", actualizado
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                "success", false,
                "message", e.getMessage(),
                "data", null
            ));
        }
    }

    // 5. Eliminar un producto (Baja lógica)
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> eliminar(@PathVariable Long id) {
        try {
            service.eliminar(id);
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Producto eliminado (inactivado) correctamente",
                "data", null
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "success", false,
                "message", "Error al eliminar el producto",
                "data", null
            ));
        }
    }
}