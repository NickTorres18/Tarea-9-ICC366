import java.util.LinkedList;
import java.util.List;

/**
 * Clase para representar un par clave-valor (Usuario-Contraseña) dentro de la tabla hash.
 */
class ParUsuario {
    String nombreUsuario;
    String contrasena;

    public ParUsuario(String nombreUsuario, String contrasena) {
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
    }

    @Override
    public String toString() {
        return "(" + nombreUsuario + ", " + contrasena + ")";
    }
}

/**
 * Implementación de una Tabla Hash personalizada usando encadenamiento separado
 * para gestionar el registro de usuarios.
 */
public class TablaHashUsuarios {
    private List<ParUsuario>[] tabla;
    private int capacidad;

    // Constante para la capacidad inicial de la tabla
    private static final int CAPACIDAD_INICIAL = 10;

    /**
     * Constructor de la TablaHashUsuarios.
     */
    public TablaHashUsuarios() {
        this.capacidad = CAPACIDAD_INICIAL;
        // Inicializa el arreglo de listas encadenadas
        tabla = new LinkedList[capacidad];
        for (int i = 0; i < capacidad; i++) {
            tabla[i] = new LinkedList<>();
        }
    }

    /**
     * Función de hash simple: módulo de la longitud del nombre de usuario.
     * @param clave El nombre de usuario (clave).
     * @return El índice (cubeta) en la tabla.
     */
    private int funcionHash(String clave) {
        // Simple hash basado en el código hash de la cadena y el módulo de la capacidad
        return Math.abs(clave.hashCode() % capacidad);
    }

    // --- Operaciones Requeridas ---

    /**
     * Inserta un nuevo usuario (clave) y su contraseña (valor) en la tabla hash.
     * @param nombreUsuario El nombre de usuario.
     * @param contrasena La contraseña.
     * @return true si el usuario se registró exitosamente, false si ya existe.
     */
    public boolean insertar(String nombreUsuario, String contrasena) {
        // 1. Obtener el índice (cubeta)
        int indice = funcionHash(nombreUsuario);
        List<ParUsuario> lista = tabla[indice];

        // 2. Comprobar si el nombre de usuario ya existe (unicidad)
        for (ParUsuario par : lista) {
            if (par.nombreUsuario.equals(nombreUsuario)) {
                // El usuario ya existe, no se permite el registro duplicado
                return false;
            }
        }

        // 3. Insertar el nuevo par en la lista encadenada de la cubeta
        lista.add(new ParUsuario(nombreUsuario, contrasena));
        return true;
    }

    /**
     * Busca la contraseña asociada a un nombre de usuario.
     * @param nombreUsuario El nombre de usuario a buscar.
     * @return La contraseña si se encuentra, o null si el usuario no existe.
     */
    public String buscar(String nombreUsuario) {
        // 1. Obtener el índice (cubeta)
        int indice = funcionHash(nombreUsuario);
        List<ParUsuario> lista = tabla[indice];

        // 2. Buscar en la lista encadenada
        for (ParUsuario par : lista) {
            if (par.nombreUsuario.equals(nombreUsuario)) {
                // Se encontró el usuario
                return par.contrasena;
            }
        }

        // 3. No se encontró el usuario
        return null;
    }

    /**
     * El
     *
     * imina un usuario de la tabla. (Opcional, pero requerido por las reglas de implementación).
     * @param nombreUsuario El nombre de usuario a eliminar.
     * @return true si el usuario fue eliminado, false si no se encontró.
     */
    public boolean eliminar(String nombreUsuario) {
        // 1. Obtener el índice (cubeta)
        int indice = funcionHash(nombreUsuario);
        List<ParUsuario> lista = tabla[indice];

        // 2. Buscar y eliminar en la lista encadenada
        // Usamos un bucle tradicional para poder usar el índice para eliminar
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).nombreUsuario.equals(nombreUsuario)) {
                lista.remove(i);
                return true; // Eliminado exitosamente
            }
        }

        // 3. No se encontró el usuario
        return false;
    }
}