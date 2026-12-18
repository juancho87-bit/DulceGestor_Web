package com.dulcegestor.conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {
    public static Connection conectar() throws Exception {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String usuario = "root";
        String clave = "8701";
        return DriverManager.getConnection(url, usuario, clave);
    }
}