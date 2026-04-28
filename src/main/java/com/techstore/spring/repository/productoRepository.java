package com.techstore.spring.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.techstore.spring.DTO.productoDTO;

@Repository
public class productoRepository {

    private final JdbcTemplate jdbcTemplate;
    
    public productoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    //Metodo para obtener todos los productos 
    public List<productoDTO> obtenerProductos() {
        String sql = "CALL sp_get_productos()";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            productoDTO producto = new productoDTO();
            producto.setId(rs.getLong("id"));
            producto.setNombre(rs.getString("nombre"));
            producto.setDescripcion(rs.getString("descripcion"));
            producto.setPrecio(rs.getDouble("precio"));
            producto.setStock(rs.getInt("stock"));
            producto.setId_categoria(rs.getLong("id_categoria"));
            producto.setCategoria(rs.getString("categoria"));
            producto.setEstado(rs.getBoolean("estado"));
            return producto;
        });
    }

    //Metodo para obtener un producto por su id
    public productoDTO obtenerProductoPorId(Long id) {
        String sql = "CALL sp_get_producto_by_id(?)";
        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                productoDTO producto = new productoDTO();
                producto.setId(rs.getLong("id"));
                producto.setNombre(rs.getString("nombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setPrecio(rs.getDouble("precio"));
                producto.setStock(rs.getInt("stock"));
                producto.setId_categoria(rs.getLong("id_categoria"));
                producto.setCategoria(rs.getString("categoria"));
                producto.setEstado(rs.getBoolean("estado"));
                return producto;
            }, id);
        } catch (Exception e) {
            return null; // Si no se encuentra el producto, retorna null
        }
    }
    
    //Metodo para crear un nuevo producto
    public productoDTO crearProducto(productoDTO producto) {
        String sql = "CALL sp_crear_producto(?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, producto.getNombre(), producto.getDescripcion(), producto.getPrecio(), producto.getStock(), producto.getId_categoria());
        return producto;
    }

    //Metodo para actualizar un producto existente
    public productoDTO actualizarProducto(productoDTO producto) {
        String sql = "CALL sp_actualizar_producto(?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, producto.getId(), producto.getNombre(), producto.getDescripcion(), producto.getPrecio(), producto.getStock(), producto.getId_categoria());
        return producto;
    }

    //Metodo para eliminar un producto (cambiar su estado a inactivo)
    public boolean eliminarProducto(Long id) {
        String sql = "CALL sp_eliminar_producto(?)";
        jdbcTemplate.update(sql, id);
        return true; // Retorna true si la operación fue exitosa
    }
}
