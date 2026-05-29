package ec.edu.unl.SistemaFacturacion;

import ec.edu.unl.SistemaFacturacion.domain.Factura;
import ec.edu.unl.SistemaFacturacion.domain.Usuario;
import ec.edu.unl.SistemaFacturacion.repository.FacturaRepository;
import ec.edu.unl.SistemaFacturacion.repository.MySqlFacturaRepository;
import ec.edu.unl.SistemaFacturacion.repository.UsuarioDAO;
import ec.edu.unl.SistemaFacturacion.service.FacturaGenerator;
import ec.edu.unl.SistemaFacturacion.service.ImpuestoCalculator;
import ec.edu.unl.SistemaFacturacion.service.Notificador;
import ec.edu.unl.SistemaFacturacion.service.PDFFacturaGenerator;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== INICIANDO SISTEMA DE FACTURACIÓN (SOLID) ===\n");

        // 1. Demostración del Principio SRP (Usuario)
        System.out.println("--- 1. PROCESANDO USUARIO (SRP) ---");
        Usuario nuevoUsuario = new Usuario("Paolo", "paolo@ejemplo.com");
        UsuarioDAO usuarioDB = new UsuarioDAO();
        Notificador emailService = new Notificador();

        usuarioDB.guardar(nuevoUsuario);
        emailService.enviarCorreo(nuevoUsuario);

        System.out.println("\n--- 2. PROCESANDO FACTURA (CASO INTEGRADOR) ---");
        // 2. Demostración del Caso Integrador
        FacturaGenerator generadorPDF = new PDFFacturaGenerator();
        ImpuestoCalculator calculadora = new ImpuestoCalculator();
        FacturaRepository baseDeDatos = new MySqlFacturaRepository();

        // Ejecución del flujo
        Factura miFactura = generadorPDF.generarFactura("FAC-001", 150.00);
        calculadora.calcularImpuestos(miFactura);
        baseDeDatos.guardar(miFactura);

        System.out.println("\n=== PROCESO FINALIZADO CON ÉXITO ===");
    }
}