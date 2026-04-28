package com.techstore.spring.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.techstore.spring.DTO.usuarioDTO;

@Repository
public class authRepository {

    private final JdbcTemplate jdbcTemplate;

    public authRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    //Metodo para registrar un nuevo usuario
    //Con procedimiento almacenado
    public usuarioDTO registrarUsuario(usuarioDTO usuario) {
        String sql = "CALL sp_registrar_usuario(?, ?, ?, ?)";
        jdbcTemplate.update(sql, usuario.getUsername(), usuario.getPassword_hash(), usuario.getNombres(), usuario.getRol());
        return usuario;
    }

    //Metodo para loguear un usuario
    public usuarioDTO login(String username) {
        String sql = "CALL sp_get_usuario_login(?)";

        try{
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                usuarioDTO usuario = new usuarioDTO();
                usuario.setId(rs.getLong("id"));
                usuario.setUsername(rs.getString("username"));
                usuario.setPassword_hash(rs.getString("password_hash"));
                usuario.setNombres(rs.getString("nombres"));
                usuario.setRol(rs.getString("rol"));
                usuario.setEstado(rs.getBoolean("estado"));
                return usuario;
            }, username);
        } catch (Exception e) {
            return null; // Si no se encuentra el usuario, retorna null
        }
    }
}
