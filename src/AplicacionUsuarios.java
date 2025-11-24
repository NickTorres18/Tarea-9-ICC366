import java.util.Scanner;

public class AplicacionUsuarios {
    // Instancia de nuestra tabla hash personalizada para almacenar usuarios
    private TablaHashUsuarios registroUsuarios = new TablaHashUsuarios();
    private Scanner scanner = new Scanner(System.in);

    /**
     * Muestra el menú de opciones.
     * ¡Menú actualizado para incluir la opción de eliminar!
     */
    private void mostrarMenu() {
        System.out.println("\n=== Sistema de Registro y Validación de Usuarios ===");
        System.out.println("1.  Registrar nuevo usuario");
        System.out.println("2.  Validar acceso de usuario");
        System.out.println("3.  Eliminar usuario");
        System.out.println("4.   Salir de la aplicación");
        System.out.print("Seleccione una opción: ");
    }

    // ... (registrarUsuario() y validarUsuario() son iguales) ...

    /**
     * Lógica para registrar un nuevo usuario.
     */
    private void registrarUsuario() {
        System.out.println("\n--- Registro de Nuevo Usuario ---");
        System.out.print("Ingrese nombre de usuario: ");
        String usuario = scanner.nextLine();
        System.out.print("Ingrese contraseña: ");
        String contrasena = scanner.nextLine();

        // Intentar insertar en la tabla hash
        boolean registroExitoso = registroUsuarios.insertar(usuario, contrasena);

        if (registroExitoso) {
            System.out.println(" ¡Usuario '" + usuario + "' registrado exitosamente!");
        } else {
            System.out.println(" Error: El nombre de usuario '" + usuario + "' ya existe. Pruebe con otro.");
        }
    }

    /**
     * Lógica para validar el acceso de un usuario.
     */
    private void validarUsuario() {
        System.out.println("\n--- Validación de Acceso ---");
        System.out.print("Ingrese nombre de usuario: ");
        String usuario = scanner.nextLine();
        System.out.print("Ingrese contraseña: ");
        String contrasenaIngresada = scanner.nextLine();

        // 1. Buscar la contraseña almacenada para el usuario
        String contrasenaAlmacenada = registroUsuarios.buscar(usuario);

        if (contrasenaAlmacenada == null) {
            // El usuario no existe
            System.out.println(" Error de Acceso: El nombre de usuario no se encuentra registrado.");
        } else if (contrasenaAlmacenada.equals(contrasenaIngresada)) {
            // Contraseña coincide
            System.out.println(" Acceso Exitoso: ¡Bienvenido/a, " + usuario + "!");
        } else {
            // Contraseña incorrecta
            System.out.println(" Error de Acceso: Contraseña incorrecta para el usuario '" + usuario + "'.");
        }
    }

    /**
     * Lógica para eliminar un usuario.
     */
    private void eliminarUsuario() {
        System.out.println("\n--- Eliminación de Usuario ---");
        System.out.print("Ingrese nombre de usuario a eliminar: ");
        String usuario = scanner.nextLine();

        boolean eliminado = registroUsuarios.eliminar(usuario);

        if (eliminado) {
            System.out.println(" Usuario '" + usuario + "' eliminado exitosamente de la tabla hash.");
        } else {
            System.out.println(" Error: El usuario '" + usuario + "' no se encontró en el registro.");
        }
    }

    /**
     * Bucle principal de la aplicación.
     */
    public void ejecutar() {
        int opcion;
        do {
            mostrarMenu();
            try {
                String input = scanner.nextLine();
                opcion = Integer.parseInt(input);

                switch (opcion) {
                    case 1:
                        registrarUsuario();
                        break;
                    case 2:
                        validarUsuario();
                        break;
                    case 3:
                        eliminarUsuario(); // Llamada al nuevo método
                        break;
                    case 4:
                        System.out.println("\n Saliendo de la aplicación. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println(" Opción no válida. Por favor, seleccione 1, 2, 3 o 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                opcion = 0; // Para mantener el bucle
            }
        } while (opcion != 4); // Cambiado a 4 para salir
        scanner.close();}


    public static void main(String[] args) {
        AplicacionUsuarios app = new AplicacionUsuarios();
        app.ejecutar();
    }
}