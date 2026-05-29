package ec.edu.unl.SistemaFacturacion.repository;

import ec.edu.unl.SistemaFacturacion.domain.Factura;

public interface FacturaRepository {
    void guardar(Factura factura);
}
