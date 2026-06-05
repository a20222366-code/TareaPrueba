package com.example.lab_practica.Daos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class DaoBase {

    public Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Veterinaria",
                "root",
                "root"
        );
    }

    public abstract void crear(Object o);

    public abstract void borrar(int id);
}