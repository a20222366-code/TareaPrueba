package com.example.lab_practica.Daos;

import com.example.lab_practica.Beans.Dueno;

import java.sql.*;
import java.util.ArrayList;

public class DuenoDao extends DaoBase {

    @Override
    public void crear(Object o) {

    }

    @Override
    public void borrar(int id) {

    }

    public ArrayList<Dueno> listarDuenos() {

        ArrayList<Dueno> lista = new ArrayList<>();

        String sql = "SELECT * FROM dueno";

        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {

                Dueno dueno = new Dueno();

                dueno.setIdDueno(
                        rs.getInt("iddueno"));

                dueno.setNombre(
                        rs.getString("nombre"));

                dueno.setTelefono(
                        rs.getString("telefono"));

                lista.add(dueno);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}