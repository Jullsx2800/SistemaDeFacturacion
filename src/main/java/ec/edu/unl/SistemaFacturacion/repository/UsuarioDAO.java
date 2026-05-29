package ec.edu.unl.SistemaFacturacion.repository;

import ec.edu.unl.SistemaFacturacion.domain.Usuario;

public class UsuarioDAO {
    public void guardar(Usuario u) {
        System.out.println("Estableciendo conexión con la base de datos...");
        System.out.println("Operación exitosa: Usuario '" + u.getNombre() + "' almacenado en la tabla correspondiente.");
    }
}
