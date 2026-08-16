/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ult.bancoutl.rest;
/**
 *
 * @author juanp
 */
import com.google.gson.Gson;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import org.utl.bancoutl.controller.DepositoControl;
import org.utl.bancoutl.model.Deposito;
import org.utl.bancoutl.model.Saldo;

@Path("cuentaNueva")
public class RESTDeposito {
    
    @Path("getAll")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll(){
        
        String out = null;
        DepositoControl cd = new DepositoControl();
        List<Saldo> vista_saldo = new ArrayList<>();
        
        try {
            System.out.println("Entramos al try de getALL");
            
            //A nuestra lista de tipo Saldo le concatenamos el getAll del controlador
            //Con todos los datos de la bd ya cargados
            vista_saldo = cd.getAll();
            //Lo que nos va devolver ahora el out, es una cadena de tipo JSON
            out = new Gson().toJson(vista_saldo);
            
        } catch (Exception e) {
            {
                out = """
            {"error":"Error interno del servidor, comunicate al rea de sistemas"}
            """;
            }
        }
        //Retornamos un JSON
    return Response.ok(out).build();
    }
    
    
    
    
        
    
@Path("insert")
@POST
@Produces(MediaType.APPLICATION_JSON)
public Response insertar(@FormParam("datos") @DefaultValue("") String datos) {
    Gson objGS = new Gson();
    Deposito d = objGS.fromJson(datos, Deposito.class);
    String out = "";
    DepositoControl dc = new DepositoControl();
    
    try {
        dc.crearCuenta(d);
        out = objGS.toJson(d);
    } catch (Exception ex) {
        ex.printStackTrace();
        out = "{\"error\":\"Error interno de BD, contacta al administrador\"}";
    }
    
    return Response.status(Response.Status.OK).entity(out).build();
}
}
