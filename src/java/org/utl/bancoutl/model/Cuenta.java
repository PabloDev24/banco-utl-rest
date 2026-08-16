
package org.utl.bancoutl.model;

/**
 *
 * @author juanp
 */
public class Cuenta {
    private int idCuenta;
    private String numCuenta;
    private String fechaCreacion;
    private String sucursal;
    private Cliente cliente;

    public Cuenta() {
    }

    public Cuenta(int idCuenta, String numCuenta, String fechaCreacion, String sucursal, Cliente cliente) {
        this.idCuenta = idCuenta;
        this.numCuenta = numCuenta;
        this.fechaCreacion = fechaCreacion;
        this.sucursal = sucursal;
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getIdCuenta() {
        return idCuenta;
    }

    public void setIdCuenta(int idCuenta) {
        this.idCuenta = idCuenta;
    }

    public String getNumCuenta() {
        return numCuenta;
    }

    public void setNumCuenta(String numCuenta) {
        this.numCuenta = numCuenta;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        this.sucursal = sucursal;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cuenta{");
        sb.append("idCuenta:").append(idCuenta);
        sb.append(", numCuenta:").append(numCuenta);
        sb.append(", fechaCreacion:").append(fechaCreacion);
        sb.append(", sucursal:").append(sucursal);
        sb.append(", cliente:").append(cliente.toString());
        sb.append('}');
        return sb.toString();
    }
    
    
    
    
    
    
    
}
