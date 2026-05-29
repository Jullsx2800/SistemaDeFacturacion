package ec.edu.unl.SistemaFacturacion.domain;

public class Factura {
    private String codigo;
    private double subtotal;

    public Factura(String codigo, double subtotal) {
        this.codigo = codigo;
        this.subtotal = subtotal;
    }

    public String getCodigo() { return codigo; }
    public double getSubtotal() { return subtotal; }
}
