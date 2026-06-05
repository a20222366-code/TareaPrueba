package com.example.lab_practica.Daos;

import com.example.lab_practica.Beans.Dueno;
import com.example.lab_practica.Beans.Especie;
import com.example.lab_practica.Beans.Mascota;
import com.example.lab_practica.Beans.Veterinario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MascotaDao extends DaoBase {

    @Override
    public void crear(Object o) {

        Mascota mascota = (Mascota) o;

        String sql =
                "INSERT INTO mascota " +
                        "(nombre, edad, peso, especie_id, veterinario_id, dueno_id) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setString(1, mascota.getNombre());
            st.setInt(2, mascota.getEdad());
            st.setDouble(3, mascota.getPeso());

            st.setInt(4, mascota.getEspecie().getIdEspecie());
            st.setInt(5, mascota.getVeterinario().getIdVeterinario());
            st.setInt(6, mascota.getDueno().getIdDueno());

            st.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void borrar(int id) {

        String sql = "DELETE FROM mascota WHERE idmascota = ?";

        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, id);

            st.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //Metodo para listar mascotas
    public ArrayList<Mascota> listarMascotas() {

        ArrayList<Mascota> lista = new ArrayList<>();

        String sql =
                "SELECT m.*, " +
                        "e.idespecie, e.nombre AS nombreEspecie, " +
                        "v.idveterinario, v.nombre AS nombreVeterinario, " +
                        "d.iddueno, d.nombre AS nombreDueno " +
                        "FROM mascota m " +
                        "INNER JOIN especie e ON m.especie_id = e.idespecie " +
                        "INNER JOIN veterinario v ON m.veterinario_id = v.idveterinario " +
                        "INNER JOIN dueno d ON m.dueno_id = d.iddueno";

        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {

                Mascota mascota = new Mascota();

                mascota.setIdMascota(rs.getInt("idmascota"));
                mascota.setNombre(rs.getString("nombre"));
                mascota.setEdad(rs.getInt("edad"));
                mascota.setPeso(rs.getDouble("peso"));

                Especie especie = new Especie();
                especie.setIdEspecie(rs.getInt("idespecie"));
                especie.setNombre(rs.getString("nombreEspecie"));

                Veterinario veterinario = new Veterinario();
                veterinario.setIdVeterinario(rs.getInt("idveterinario"));
                veterinario.setNombre(rs.getString("nombreVeterinario"));

                Dueno dueno = new Dueno();
                dueno.setIdDueno(rs.getInt("iddueno"));
                dueno.setNombre(rs.getString("nombreDueno"));

                mascota.setEspecie(especie);
                mascota.setVeterinario(veterinario);
                mascota.setDueno(dueno);

                lista.add(mascota);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    //Lustamos mascotas por especie
    public ArrayList<Mascota> listarMascotasPorEspecie(int idEspecie) {

        ArrayList<Mascota> lista = new ArrayList<>();

        String sql =
                "SELECT m.*, " +
                        "e.idespecie, e.nombre AS nombreEspecie, " +
                        "v.idveterinario, v.nombre AS nombreVeterinario, " +
                        "d.iddueno, d.nombre AS nombreDueno " +
                        "FROM mascota m " +
                        "INNER JOIN especie e ON m.especie_id = e.idespecie " +
                        "INNER JOIN veterinario v ON m.veterinario_id = v.idveterinario " +
                        "INNER JOIN dueno d ON m.dueno_id = d.iddueno " +
                        "WHERE m.especie_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, idEspecie);

            try (ResultSet rs = st.executeQuery()) {

                while (rs.next()) {

                    Mascota mascota = new Mascota();

                    mascota.setIdMascota(rs.getInt("idmascota"));
                    mascota.setNombre(rs.getString("nombre"));
                    mascota.setEdad(rs.getInt("edad"));
                    mascota.setPeso(rs.getDouble("peso"));

                    Especie especie = new Especie();
                    especie.setIdEspecie(rs.getInt("idespecie"));
                    especie.setNombre(rs.getString("nombreEspecie"));

                    Veterinario veterinario = new Veterinario();
                    veterinario.setIdVeterinario(rs.getInt("idveterinario"));
                    veterinario.setNombre(rs.getString("nombreVeterinario"));

                    Dueno dueno = new Dueno();
                    dueno.setIdDueno(rs.getInt("iddueno"));
                    dueno.setNombre(rs.getString("nombreDueno"));

                    mascota.setEspecie(especie);
                    mascota.setVeterinario(veterinario);
                    mascota.setDueno(dueno);

                    lista.add(mascota);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }






}