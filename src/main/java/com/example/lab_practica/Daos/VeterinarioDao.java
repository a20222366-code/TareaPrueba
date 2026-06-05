package com.example.lab_practica.Daos;

import com.example.lab_practica.Beans.Veterinario;

import java.sql.*;
import java.util.ArrayList;

public class VeterinarioDao extends DaoBase {

    @Override
    public void crear(Object o) {

    }

    @Override
    public void borrar(int id) {

    }

    public ArrayList<Veterinario> listarVeterinarios() {

        ArrayList<Veterinario> lista = new ArrayList<>();

        String sql = "SELECT * FROM veterinario";

        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {

                Veterinario veterinario = new Veterinario();

                veterinario.setIdVeterinario(
                        rs.getInt("idveterinario"));

                veterinario.setNombre(
                        rs.getString("nombre"));

                veterinario.setEspecialidad(
                        rs.getString("especialidad"));

                lista.add(veterinario);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
