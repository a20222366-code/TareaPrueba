package com.example.lab_practica.Daos;

import com.example.lab_practica.Beans.Especie;

import java.sql.*;
import java.util.ArrayList;

public class EspecieDao extends DaoBase {

    @Override
    public void crear(Object o) {

    }

    @Override
    public void borrar(int id) {

    }

    public ArrayList<Especie> listarEspecies() {

        ArrayList<Especie> lista = new ArrayList<>();

        String sql = "SELECT * FROM especie";

        try(Connection conn = getConnection();
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery()) {

            while(rs.next()) {

                Especie especie = new Especie();

                especie.setIdEspecie(
                        rs.getInt("idespecie"));

                especie.setNombre(
                        rs.getString("nombre"));

                lista.add(especie);
            }

        } catch(SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
