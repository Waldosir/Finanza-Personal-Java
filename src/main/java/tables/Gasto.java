package tables;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static tables.TIPO_PAGO.EFECTIVO;
import static tables.TIPO_PAGO.TARJETA;


public class Gasto {

    private final Integer id;
    private String dato_gastos;
    private BigDecimal cantidad;
    private Optional<String> tipo_gasto;
    private  TIPO_PAGO forma_pago;
    private LocalDate fecha;
    private final static String[] CREATEColumns = {"nombre del gastos", "cantidad", "tipo de gasto (opcion a none)", "forma de pago (TARJETA, EFECTIVO)", "fecha"};

    public Gasto(Integer id, String dato_gastos, BigDecimal cantidad, String tipo_gasto, String forma_pago, LocalDate fecha) { //Usado para leer datos
        this.id = id;
        this.dato_gastos = dato_gastos;
        this.cantidad = cantidad;
        this.tipo_gasto = Optional.ofNullable(tipo_gasto);
        this.forma_pago = TIPO_PAGO.valueOf(forma_pago);
        this.fecha = fecha;
    }

    public Gasto(String dato_gastos, BigDecimal cantidad, String tipo_gasto, String forma_pago, LocalDate fecha) { //Usado cuando se crea un nuevo gasto
        this.id = null;
        this.dato_gastos = dato_gastos;
        this.cantidad = cantidad;
        if("none".equals(tipo_gasto) || "None".equals(tipo_gasto)){
            this.tipo_gasto = Optional.empty();
        }
        else{
            this.tipo_gasto = Optional.ofNullable(tipo_gasto);
        }
        this.forma_pago = TIPO_PAGO.valueOf(forma_pago);
        this.fecha = fecha;
    }
    

    public Integer getId() {
        return id;
    }

    public String getDato_gastos() {
        return dato_gastos;
    }

    public BigDecimal getCantidad() {
        return cantidad;
    }

    public String getTipo_gasto() {
        return tipo_gasto.orElse(null);
    }

    public String getForma_pago() {
        return forma_pago.toString();
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public static String[] getCREATEColumns() {
        return CREATEColumns;
    }

    public void setDato_gastos(String dato_gastos) {
        this.dato_gastos = !"none".equals(dato_gastos) ? dato_gastos : this.dato_gastos;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = !"none".equals(cantidad) ? BigDecimal.valueOf(Double.parseDouble(cantidad)) : this.cantidad;
    }

    public void setTipo_gasto(String tipo_gasto) {
        if("null".equals(tipo_gasto)){
            this.tipo_gasto = Optional.empty();
            return;
        }
        this.tipo_gasto = !"none".equals(tipo_gasto) ? Optional.of(tipo_gasto) : this.tipo_gasto;
    }

    public void setForma_pago(String forma_pago) {
        this.forma_pago = !"none".equals(forma_pago) ? TIPO_PAGO.valueOf(forma_pago) : this.forma_pago;
    }

    public void setFecha(String fecha) {
        this.fecha = !"none".equals(fecha) ? LocalDate.parse(fecha) : this.fecha;
    }

    public String toString(){
        return "ID: " + id + ", Dato Gasto: " + dato_gastos + ", Cantidad: " + cantidad + ", Tipo Gasto: " + tipo_gasto.orElse("Null") + ", Forma Pago: " + forma_pago + ", Fecha: " + fecha;
    }
}
