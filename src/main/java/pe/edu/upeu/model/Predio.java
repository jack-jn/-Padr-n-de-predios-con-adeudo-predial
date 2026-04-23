package pe.edu.upeu.model;

import pe.edu.upeu.enums.EstadoPago;

public class Predio {

    private String claveCatastral;
    private String propietario;
    private String direccion;
    private double montoAdeudado;
    private int aniosDeuda;
    private EstadoPago estadoPago;

    // Constructor vacío
    public Predio() {
    }

    // Constructor con parámetros
    public Predio(String claveCatastral, String propietario, String direccion,
                  double montoAdeudado, int aniosDeuda, EstadoPago estadoPago) {
        this.claveCatastral = claveCatastral;
        this.propietario = propietario;
        this.direccion = direccion;
        this.montoAdeudado = montoAdeudado;
        this.aniosDeuda = aniosDeuda;
        this.estadoPago = estadoPago;
    }

    // Getters y Setters

    public String getClaveCatastral() {
        return claveCatastral;
    }

    public void setClaveCatastral(String claveCatastral) {
        this.claveCatastral = claveCatastral;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getMontoAdeudado() {
        return montoAdeudado;
    }

    public void setMontoAdeudado(double montoAdeudado) {
        this.montoAdeudado = montoAdeudado;
    }

    public int getAniosDeuda() {
        return aniosDeuda;
    }

    public void setAniosDeuda(int aniosDeuda) {
        this.aniosDeuda = aniosDeuda;
    }

    public EstadoPago getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(EstadoPago estadoPago) {
        this.estadoPago = estadoPago;
    }

    // Método toString (opcional pero útil)
    @Override
    public String toString() {
        return "Predio{" +
                "claveCatastral='" + claveCatastral + '\'' +
                ", propietario='" + propietario + '\'' +
                ", direccion='" + direccion + '\'' +
                ", montoAdeudado=" + montoAdeudado +
                ", aniosDeuda=" + aniosDeuda +
                ", estadoPago=" + estadoPago +
                '}';
    }
}