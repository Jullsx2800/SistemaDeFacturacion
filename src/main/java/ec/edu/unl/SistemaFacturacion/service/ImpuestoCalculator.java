package ec.edu.unl.SistemaFacturacion.service;

import ec.edu.unl.SistemaFacturacion.domain.Factura;

public class ImpuestoCalculator {
    private static final double TASA_IVA = 0.15;

    public double calcularImpuestos(Factura factura) {
        double impuestoCalculado = factura.getSubtotal() * TASA_IVA;
        System.out.println("Procesando tasas gubernamentales...");
        System.out.println("Monto del IVA calculado para la factura " + factura.getCodigo() + ": $" + impuestoCalculado);
        return impuestoCalculado;
    }
}
