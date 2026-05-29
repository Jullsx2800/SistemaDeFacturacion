package ec.edu.unl.SistemaFacturacion.repository;

import ec.edu.unl.SistemaFacturacion.domain.Factura;

public class MySqlFacturaRepository implements FacturaRepository {
    @Override
    public void guardar(Factura factura) {
        System.out.println("Abriendo canal seguro de red JDBC con el servidor MySQL...");
        System.out.println("Ejecutando sentencia: INSERT INTO facturas VALUES ('" + factura.getCodigo() + "', " + factura.getSubtotal() + ");");
        System.out.println("Registro guardado y transacción confirmada en MySQL de forma satisfactoria.");
    }
}
