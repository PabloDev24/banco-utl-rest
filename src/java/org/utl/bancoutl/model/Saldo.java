package org.utl.bancoutl.model;

/**
 *
 * @author juanp
 */
public class Saldo {
    
    private String cliente;
    private String noCuenta;
    private String saldoFavor;
    private String saldoContra;

    public Saldo() {
    }

    public Saldo(String cliente, String noCuenta, String saldoFavor, String saldoContra) {
        this.cliente = cliente;
        this.noCuenta = noCuenta;
        this.saldoFavor = saldoFavor;
        this.saldoContra = saldoContra;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getNoCuenta() {
        return noCuenta;
    }

    public void setNoCuenta(String noCuenta) {
        this.noCuenta = noCuenta;
    }

    public String getSaldoFavor() {
        return saldoFavor;
    }

    public void setSaldoFavor(String saldoFavor) {
        this.saldoFavor = saldoFavor;
    }

    public String getSaldoContra() {
        return saldoContra;
    }

    public void setSaldoContra(String saldoContra) {
        this.saldoContra = saldoContra;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Saldo{");
        sb.append("cliente:").append(cliente);
        sb.append(", noCuenta:").append(noCuenta);
        sb.append(", saldoFavor:").append(saldoFavor);
        sb.append(", saldoContra:").append(saldoContra);
        sb.append('}');
        return sb.toString();
    }
    
    
    
}
