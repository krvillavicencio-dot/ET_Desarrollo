package com.ejemplo.HungerGames.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    public static final String URL = "jdbc:mysql://localhost:3306/rebeldes_panem";
    public static final String USUARIO = "root";
    public static final String CLAVE = "";

    private ConexionBD(){

    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USUARIO,CLAVE);
    }


}
