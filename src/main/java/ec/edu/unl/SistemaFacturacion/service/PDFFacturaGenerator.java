package ec.edu.unl.SistemaFacturacion.service;

import ec.edu.unl.SistemaFacturacion.domain.Factura;

public class PDFFacturaGenerator implements FacturaGenerator {
    @Override
    public Factura generarFactura(String codigo, double subtotal) {
        System.out.println("Iniciando renderizado de la plantilla gráfica...");
        System.out.println("Documento PDF exportado correctamente para el código: " + codigo);
        return new Factura(codigo, subtotal);
    }
}
