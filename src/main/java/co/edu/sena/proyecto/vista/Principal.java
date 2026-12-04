package co.edu.sena.proyecto.vista;

import co.edu.sena.proyecto.dao.ProductoDAO;
import co.edu.sena.proyecto.modelo.Producto;
import java.util.List;
import java.util.Scanner;

/**
 * Menú de consola del módulo de gestión de productos.
 */
public class Principal {

    private static final ProductoDAO DAO = new ProductoDAO();
    private static final Scanner TECLADO = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1:
                    insertarProducto();
                    break;
                case 2:
                    listarProductos();
                    break;
                case 3:
                    buscarProducto();
                    break;
                case 4:
                    actualizarProducto();
                    break;
                case 5:
                    eliminarProducto();
                    break;
                case 0:
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("=== GESTIÓN DE PRODUCTOS ===");
        System.out.println("1. Insertar producto");
        System.out.println("2. Consultar todos");
        System.out.println("3. Consultar por id");
        System.out.println("4. Actualizar producto");
        System.out.println("5. Eliminar producto");
        System.out.println("0. Salir");
    }

    private static void insertarProducto() {
        Producto producto = leerDatosProducto();
        if (producto == null) {
            return;
        }
        System.out.println(DAO.insertar(producto) ? "Producto guardado." : "No se pudo guardar.");
    }

    private static void listarProductos() {
        List<Producto> productos = DAO.consultarTodos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        for (Producto producto : productos) {
            System.out.println(producto);
        }
    }

    private static void buscarProducto() {
        int id = leerEntero("Id del producto: ");
        Producto producto = DAO.consultarPorId(id);
        System.out.println(producto != null ? producto : "No existe un producto con ese id.");
    }

    private static void actualizarProducto() {
        int id = leerEntero("Id del producto a actualizar: ");
        if (DAO.consultarPorId(id) == null) {
            System.out.println("No existe un producto con ese id.");
            return;
        }
        Producto producto = leerDatosProducto();
        if (producto == null) {
            return;
        }
        producto.setId(id);
        System.out.println(DAO.actualizar(producto) ? "Producto actualizado." : "No se pudo actualizar.");
    }

    private static void eliminarProducto() {
        int id = leerEntero("Id del producto a eliminar: ");
        System.out.println(DAO.eliminar(id) ? "Producto eliminado." : "No se eliminó ningún producto.");
    }

    /** Lee y valida los datos de un producto; retorna null si son inválidos. */
    private static Producto leerDatosProducto() {
        System.out.print("Nombre: ");
        String nombre = TECLADO.nextLine().trim();
        if (nombre.isEmpty() || nombre.length() > 100) {
            System.out.println("El nombre es obligatorio y debe tener máximo 100 caracteres.");
            return null;
        }
        double precio = leerDecimal("Precio: ");
        int cantidad = leerEntero("Cantidad: ");
        if (precio < 0 || cantidad < 0) {
            System.out.println("El precio y la cantidad no pueden ser negativos.");
            return null;
        }
        return new Producto(0, nombre, precio, cantidad);
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(TECLADO.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    private static double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(TECLADO.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }
}
