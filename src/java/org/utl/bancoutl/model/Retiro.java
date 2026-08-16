package org.utl.bancoutl.model;

/**
 *
 * @author juanp
 */
public class Retiro {
    private int idRetiro;
    private Cuenta cuenta;
    private String fechaMovimiento;
    private String horaMovimiento;
    private double monto;

    public Retiro() {
    }

    public Retiro(int idRetiro, Cuenta cuenta, String fechaMovimiento, String horaMovimiento, double monto) {
        this.idRetiro = idRetiro;
        this.cuenta = cuenta;
        this.fechaMovimiento = fechaMovimiento;
        this.horaMovimiento = horaMovimiento;
        this.monto = monto;
    }

    public int getIdRetiro() {
        return idRetiro;
    }

    public void setIdRetiro(int idRetiro) {
        this.idRetiro = idRetiro;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public String getFechaMovimiento() {
        return fechaMovimiento;
    }

    public void setFechaMovimiento(String fechaMovimiento) {
        this.fechaMovimiento = fechaMovimiento;
    }

    public String getHoraMovimiento() {
        return horaMovimiento;
    }

    public void setHoraMovimiento(String horaMovimiento) {
        this.horaMovimiento = horaMovimiento;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Retiro{");
        sb.append("idRetiro:").append(idRetiro);
        sb.append(", cuenta:").append(cuenta.toString());
        sb.append(", fechaMovimiento:").append(fechaMovimiento);
        sb.append(", horaMovimiento:").append(horaMovimiento);
        sb.append(", monto:").append(monto);
        sb.append('}');
        return sb.toString();
    }
    
    
    
    
}
