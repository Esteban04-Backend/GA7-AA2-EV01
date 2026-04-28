/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jdbctest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author LOQ CI5
 */
public class Jdbctest {

    public static void main(String[] args) {
        String usuario="root";
        String password="";
        String url="jdbc:mysql://localhost:3306/jdbctest";
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        try {
            conexion = DriverManager.getConnection(url, usuario, password);
            statement =conexion.createStatement();
            rs =statement.executeQuery("SELECT * FROM usuarios");
            while (rs.next()){
                System.out.println(rs.getString("Nombre"));
            }
            
            
            //Insercion de Datos
            statement.execute("INSERT INTO `usuarios` (`Id`, `Nombre`) VALUES (NULL, 'Luis');");
            System.out.println("");
            rs =statement.executeQuery("SELECT * FROM usuarios");
            while (rs.next()){
                System.out.println(rs.getString("Nombre"));
            }
            
            //Actualizacion de Datos
            statement.execute("UPDATE `usuarios` SET `Nombre` = 'Raul' WHERE `usuarios`.`Id` = 2;");
            System.out.println("");
            rs =statement.executeQuery("SELECT * FROM usuarios");
            while (rs.next()){
                System.out.println(rs.getString("Nombre"));
            }
            
            //Eliminacion de Datos
            statement.execute("DELETE FROM `usuarios` WHERE `usuarios`.`Id` = 4");
            System.out.println("");
            rs =statement.executeQuery("SELECT * FROM usuarios");
            while (rs.next()){
                System.out.println(rs.getString("Nombre"));
            }
            
        } catch (SQLException ex) {
            System.getLogger(Jdbctest.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
