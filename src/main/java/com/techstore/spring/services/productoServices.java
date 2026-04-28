package com.techstore.spring.services;

import java.util.List;
import org.springframework.stereotype.Service;
import com.techstore.spring.DTO.productoDTO;
import com.techstore.spring.repository.productoRepository;

@Service
public class productoServices {

    private final productoRepository repository;

    public productoServices(productoRepository repository) {
        this.repository = repository;
    }

    public List<productoDTO> listar() {
        return repository.obtenerProductos();
    }

    public productoDTO buscar(Long id) {
        return repository.obtenerProductoPorId(id);
    }

    public productoDTO guardar(productoDTO producto) {
       
        if(producto.getNombre() == null || producto.getNombre().isEmpty()) {
            throw new RuntimeException("El nombre del producto es obligatorio");
        }

        if (producto.getPrecio() <= 0) {
            throw new RuntimeException("El precio debe ser mayor a 0");
        }

        return repository.crearProducto(producto);
    }

    public void eliminar(Long id) {
        repository.eliminarProducto(id);
    }


}
