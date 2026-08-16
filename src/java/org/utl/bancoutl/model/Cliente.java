package org.utl.bancoutl.model;

/**
 *
 * @author juanp
 */
public class Cliente {
    
    private int idCliente;
    private String nombre;
    private String apellidop;
    private String apellidom;
    private String email;
    private String telefono;

    public Cliente() {
    }

    public Cliente(String nombre, String apellidop, String apellidom, String email, String telefono) {
        this.nombre = nombre;
        this.apellidop = apellidop;
        this.apellidop = apellidom;
        this.email = email;
        this.telefono = telefono;
    }
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getApellidop() {
        return apellidop;
    }

    public void setApellidop(String apellidop) {
        this.apellidop = apellidop;
    }

    public String getApellidom() {
        return apellidom;
    }

    public void setApellidom(String apellidom) {
        this.apellidom = apellidom;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cliente{");
        sb.append("idCliente:").append(idCliente);
        sb.append(", nombre:").append(nombre);
        sb.append(", apellidop:").append(apellidop);
        sb.append(", apellidom:").append(apellidom);
        sb.append(", email:").append(email);
        sb.append(", telefono:").append(telefono);
        sb.append('}');
        return sb.toString();
    }


    
    
    
}
