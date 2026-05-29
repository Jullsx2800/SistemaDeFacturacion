package ec.edu.unl.SistemaFacturacion.service;

import ec.edu.unl.SistemaFacturacion.domain.Usuario;

public class Notificador {
    public void enviarCorreo(Usuario u) {
        System.out.println("Configurando el servidor de mensajería (SMTP)...");
        System.out.println("Notificación enviada con éxito al correo: " + u.getEmail());
    }
}
