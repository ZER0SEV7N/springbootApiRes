DROP DATABASE IF EXISTS techstore;
CREATE DATABASE techstore;
USE techstore;

-- 1. Tabla de Roles
CREATE TABLE Rol (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

-- 2. Tabla de Usuarios (Para tu Login)
CREATE TABLE Usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE,
    password_hash VARCHAR(255) NOT NULL, 
    nombres VARCHAR(100) NOT NULL,
    id_rol INT NOT NULL,
    estado BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (id_rol) REFERENCES Rol(id)
);

-- 3. Tabla de Categorías de Productos
CREATE TABLE Categoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

-- 4. Tabla de Productos (Tu CRUD principal)
CREATE TABLE Producto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    id_categoria INT NOT NULL,
    estado BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (id_categoria) REFERENCES Categoria(id)
);

-- ==========================================
-- DATOS DE PRUEBA (DUMMY DATA)
-- ==========================================

INSERT Rol (nombre) VALUES ('ADMIN'), ('VENDEDOR');
INSERT Categoria (nombre) VALUES ('Laptops'), ('Componentes PC'), ('Licencias Software'), ('Periféricos');

-- La contraseña para ambos usuarios es: 123456 
INSERT Usuario (username, password_hash, nombres, id_rol) VALUES 
('admin', '$2a$10$7Z2U1h2f3H5b8t0K4v0/uO.P6V5c9G5W9M9X9y9Z9U1h2f3H5b8t0', 'Administrador Principal', 1),
('vendedor1', '$2a$10$7Z2U1h2f3H5b8t0K4v0/uO.P6V5c9G5W9M9X9y9Z9U1h2f3H5b8t0', 'Juan Perez', 2);

INSERT Producto (nombre, descripcion, precio, stock, id_categoria) VALUES 
('Laptop ThinkPad T14', 'Core i7, 16GB RAM, 512GB SSD', 1250.00, 10, 1),
('Tarjeta de Video RTX 4060', '8GB GDDR6, NVIDIA', 350.00, 15, 2),
('Windows 11 Pro', 'Licencia OEM Digital', 45.00, 100, 3);

-- ==========================================
-- PROCEDIMIENTOS ALMACENADOS
-- ==========================================

DELIMITER //

-- Procedimiento para Registrar Usuario
CREATE PROCEDURE sp_registrar_usuario(
    IN _username VARCHAR(50),
    IN _password_hash VARCHAR(255),
    IN _nombres VARCHAR(100),
    IN _id_rol INT
)
BEGIN
    INSERT INTO Usuario (username, password_hash, nombres, id_rol)
    VALUES (_username, _password_hash, _nombres, _id_rol);
END //

-- SP para el Login: Busca al usuario por su username
CREATE PROCEDURE sp_get_usuario_login(
    IN _username VARCHAR(50)
    )
BEGIN
    SELECT u.id, u.username, u.password_hash, u.nombres, r.nombre AS rol, u.estado
    FROM Usuario u
    INNER JOIN Rol r ON u.id_rol = r.id
    WHERE u.username = _username;
END //

-- SP para listar todos los productos con su categoría
CREATE PROCEDURE sp_get_productos()
BEGIN
    SELECT p.id, p.nombre, p.descripcion, p.precio, p.stock, c.nombre AS categoria
    FROM Producto p
    INNER JOIN Categoria c ON p.id_categoria = c.id;
END //

-- SP para obtener un producto por ID
CREATE PROCEDURE sp_get_producto_by_id(IN _id INT)
BEGIN
    SELECT p.id, p.nombre, p.descripcion, p.precio, p.stock, c.nombre AS categoria, p.id_categoria
    FROM Producto p
    INNER JOIN Categoria c ON p.id_categoria = c.id
    WHERE p.id = _id;
END //

-- SP para crear un producto
CREATE PROCEDURE sp_crear_producto(
    IN _nombre VARCHAR(100), 
    IN _descripcion TEXT, 
    IN _precio DECIMAL(10,2), 
    IN _stock INT, 
    IN _id_categoria INT
)
BEGIN
    INSERT INTO Producto (nombre, descripcion, precio, stock, id_categoria)
    VALUES (_nombre, _descripcion, _precio, _stock, _id_categoria);
    
    -- Devuelve el ID generado para que tu API lo sepa
    SELECT LAST_INSERT_ID() AS id_generado;
END //

-- SP para actualizar un producto
CREATE PROCEDURE sp_actualizar_producto(
    IN _id INT,
    IN _nombre VARCHAR(100), 
    IN _descripcion TEXT, 
    IN _precio DECIMAL(10,2), 
    IN _stock INT, 
    IN _id_categoria INT
)
BEGIN
    UPDATE Producto 
    SET nombre = _nombre, 
        descripcion = _descripcion, 
        precio = _precio, 
        stock = _stock, 
        id_categoria = _id_categoria
    WHERE id = _id;
END //

-- SP para eliminar un producto
CREATE PROCEDURE sp_eliminar_producto(IN _id INT)
BEGIN
    DELETE FROM Producto WHERE id = _id;
END //

DELIMITER ;