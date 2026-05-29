package ec.edu.unl.SistemaFacturacion.service;

import ec.edu.unl.SistemaFacturacion.domain.Factura;

public interface FacturaGenerator {
    Factura generarFactura(String codigo, double subtotal);
}
