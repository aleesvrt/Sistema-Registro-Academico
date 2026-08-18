/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import java.sql.*;

public class Conexion {
    private static final String Driver = "com.mysql.cj.jdbc.Driver";
    private static final String Url = "jdbc:mysql://localhost:3306/bdproyecalgoritmo";
    private static final String usuario = "root";
    private static final String clave = "root";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName(Driver);
            System.out.println("Conexion establecida correctamente");
            return DriverManager.getConnection(Url, usuario, clave);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver no encontrado: " + e.getMessage());
        }
    }

    public static class conexion {

        public conexion() {
        }
    }
}
