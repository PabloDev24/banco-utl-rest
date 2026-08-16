package org.utl.bancoutl.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.utl.bancoutl.model.Deposito;
import org.utl.bancoutl.model.Saldo;

/**
 *
 * @author juanp
 */
    
public class DepositoControl {
    
    
    public List<Saldo> getAll()throws SQLException {
        System.out.println("Llegamos al getAll");
        
    String query = "SELECT * FROM bancoutl.vista_saldo;";
        ConnectionMysql objConMySQL = new ConnectionMysql();
        Connection conn = objConMySQL.abrirConeccion();
        PreparedStatement pstmt = conn.prepareCall(query);
        ResultSet rs = pstmt.executeQuery();
        
        //Lista de tipo saldo
        List<Saldo> vista_saldo = new ArrayList<>();
        while(rs.next()){
            Saldo s=new Saldo();
            s.setCliente(rs.getString(1));
            s.setNoCuenta(rs.getString(2));
            s.setSaldoFavor(rs.getString(3));
            s.setSaldoContra(rs.getString(4));
        vista_saldo.add(s);
        }
        rs.close();
        pstmt.close();
        conn.close();
        objConMySQL.close();
        
        return vista_saldo;
    }
    
    
    public void crearCuenta(Deposito d) throws Exception {
        
        ConnectionMysql objConMySQL = new ConnectionMysql();
        Connection conn = objConMySQL.abrirConeccion();
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        System.out.println("LLegamos a crearCuenta");

        try {
            conn.setAutoCommit(false); // Iniciar transacción

            // Insertar cliente
            String query1 = "INSERT INTO cliente(nombre, apellidop, apellidom, email, telefono) VALUES (?,?,?,?,?);";
            pstmt = conn.prepareStatement(query1, PreparedStatement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, d.getCuenta().getCliente().getNombre());
            pstmt.setString(2, d.getCuenta().getCliente().getApellidop());
            pstmt.setString(3, d.getCuenta().getCliente().getApellidom());
            pstmt.setString(4, d.getCuenta().getCliente().getEmail());
            pstmt.setString(5, d.getCuenta().getCliente().getTelefono());
            pstmt.execute();
            rs = pstmt.getGeneratedKeys();
            if (rs.next()) d.getCuenta().getCliente().setIdCliente(rs.getInt(1));

            // Insertar cuenta
            String query2 = "INSERT INTO cuenta(numCuenta, fechaCreacion, sucursal, idCliente) VALUES (?, CURDATE(), ?, ?);";
            pstmt = conn.prepareStatement(query2, PreparedStatement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, d.getCuenta().getNumCuenta());
            pstmt.setString(2, d.getCuenta().getSucursal());
            pstmt.setInt(3, d.getCuenta().getCliente().getIdCliente());
            pstmt.execute();
            rs = pstmt.getGeneratedKeys();
            if (rs.next()) d.getCuenta().setIdCuenta(rs.getInt(1));

            // Insertar depósito
            String query3 = "INSERT INTO deposito (idCuenta, fechaMovimiento, horaMovimiento, monto) " +
                            "VALUES (?, CURDATE(), CURRENT_TIMESTAMP, ?);";
            pstmt = conn.prepareStatement(query3, PreparedStatement.RETURN_GENERATED_KEYS);
            pstmt.setInt(1, d.getCuenta().getIdCuenta());
            pstmt.setDouble(2, d.getMonto());
            pstmt.execute();
            rs = pstmt.getGeneratedKeys();
            if (rs.next()) d.setIdDeposito(rs.getInt(1));

            conn.commit(); // Confirmar transacción

        } catch (Exception e) {
            conn.rollback(); // Revertir en caso de error
            throw e;
        } finally {
            conn.setAutoCommit(true); // Restaurar modo auto-commit
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        }
    }
    
    
}
    
    

