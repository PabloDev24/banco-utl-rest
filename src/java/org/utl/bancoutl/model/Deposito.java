package org.utl.bancoutl.model;

/**
 *
 * @author juanp
 */
public class Deposito {

    private int idDeposito;
    private Cuenta cuenta;
    private String fechaMovimiento;
    private String horaMovimiento;
    private double monto;

    public Deposito() {
    }

    public Deposito(int idDeposito, Cuenta cuenta, String fechaMovimiento, String horaMovimiento, double monto) {
        this.idDeposito = idDeposito;
        this.cuenta = cuenta;
        this.fechaMovimiento = fechaMovimiento;
        this.horaMovimiento = horaMovimiento;
        this.monto = monto;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public int getIdDeposito() {
        return idDeposito;
    }

    public void setIdDeposito(int idDeposito) {
        this.idDeposito = idDeposito;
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
        sb.append("Deposito{");
        sb.append("idDeposito:").append(idDeposito);
        sb.append(", cuenta:").append(cuenta.toString());
        sb.append(", fechaMovimiento:").append(fechaMovimiento);
        sb.append(", horaMovimiento:").append(horaMovimiento);
        sb.append(", monto:").append(monto);
        sb.append('}');
        return sb.toString();
    }

}
