package tables;

public enum TIPO_PAGO {
    EFECTIVO("EFECTIVO"), TARJETA("TARJETA");

    private final String tipo;

    TIPO_PAGO(String tipo) {
        this.tipo = tipo;
    }

    public String toString() {
        return tipo;
    }
}
