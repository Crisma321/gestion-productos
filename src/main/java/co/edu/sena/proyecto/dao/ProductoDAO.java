package co.edu.sena.proyecto.dao;

import co.edu.sena.proyecto.modelo.Producto;
import co.edu.sena.proyecto.util.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la entidad Producto mediante JDBC.
 * Implementa las operaciones de inserción, consulta, actualización y eliminación.
 */
public class ProductoDAO {

    private static final String SQL_INSERTAR =
            "INSERT INTO producto (nombre, precio, cantidad) VALUES (?, ?, ?)";
    private static final String SQL_CONSULTAR_TODOS =
            "SELECT id, nombre, precio, cantidad FROM producto ORDER BY id";
    private static final String SQL_CONSULTAR_POR_ID =
            "SELECT id, nombre, precio, cantidad FROM producto WHERE id = ?";
    private static final String SQL_ACTUALIZAR =
            "UPDATE producto SET nombre = ?, precio = ?, cantidad = ? WHERE id = ?";
    private static final String SQL_ELIMINAR =
            "DELETE FROM producto WHERE id = ?";

    /**
     * Inserta un producto nuevo.
     *
     * @param producto producto a guardar
     * @return true si se insertó el registro
     */
    public boolean insertar(Producto producto) {
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_INSERTAR)) {
            sentencia.setString(1, producto.getNombre());
            sentencia.setDouble(2, producto.getPrecio());
            sentencia.setInt(3, producto.getCantidad());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar el producto: " + e.getMessage());
            return false;
        }
    }

    /**
     * Consulta todos los productos registrados.
     *
     * @return lista de productos (vacía si no hay registros)
     */
    public List<Producto> consultarTodos() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_CONSULTAR_TODOS);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                productos.add(convertir(resultado));
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar los productos: " + e.getMessage());
        }
        return productos;
    }

    /**
     * Consulta un producto por su identificador.
     *
     * @param id identificador del producto
     * @return el producto, o null si no existe
     */
    public Producto consultarPorId(int id) {
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_CONSULTAR_POR_ID)) {
            sentencia.setInt(1, id);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return convertir(resultado);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar el producto: " + e.getMessage());
        }
        return null;
    }

    /**
     * Actualiza los datos de un producto existente.
     *
     * @param producto producto con los datos nuevos (incluye el id)
     * @return true si se actualizó el registro
     */
    public boolean actualizar(Producto producto) {
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {
            sentencia.setString(1, producto.getNombre());
            sentencia.setDouble(2, producto.getPrecio());
            sentencia.setInt(3, producto.getCantidad());
            sentencia.setInt(4, producto.getId());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar el producto: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un producto por su identificador.
     *
     * @param id identificador del producto
     * @return true si se eliminó el registro
     */
    public boolean eliminar(int id) {
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {
            sentencia.setInt(1, id);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar el producto: " + e.getMessage());
            return false;
        }
    }

    /** Convierte la fila actual del ResultSet en un objeto Producto. */
    private Producto convertir(ResultSet resultado) throws SQLException {
        return new Producto(
                resultado.getInt("id"),
                resultado.getString("nombre"),
                resultado.getDouble("precio"),
                resultado.getInt("cantidad"));
    }
}
