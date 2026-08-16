/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.bancoutl.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.utl.bancoutl.model.Saldo;

/**
 *
 * @author juanp
 */
public class Prueba {
    
    public static void main(String[] args) {
        probarGetAll();
    }
    
public static void probarGetAll() {
    List<Saldo> listaSaldo = new ArrayList<>();
    
    DepositoControl dc = new DepositoControl();
        try {
            listaSaldo = dc.getAll();
        } catch (SQLException ex) {
            Logger.getLogger(Prueba.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    for(int i = 0; i < listaSaldo.size(); i++) {
        Saldo saldo = listaSaldo.get(i);
        System.out.println("Saldo: " + saldo.toString());
    }
}
    
}
