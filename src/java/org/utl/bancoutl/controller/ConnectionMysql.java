package org.utl.bancoutl.controller;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author carlo
 */
public class ConnectionMysql {

    Connection conn;

    public Connection abrirConeccion() {
        String user = "root";
        String password = "admin";
        String url = "jdbc:mysql://127.0.0.1:3306/bancoutl";
        String parametros = "?useSSL=false&useUnicode=true&characterEncoding=utf-8";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url+parametros, user, password);
            return conn;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void close() {
        try{
            conn.close();
        }catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("Excepcion controlada");
        }
    }
}


