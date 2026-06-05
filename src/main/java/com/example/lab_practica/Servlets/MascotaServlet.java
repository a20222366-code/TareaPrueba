package com.example.lab_practica.Servlets;

import com.example.lab_practica.Beans.Mascota;
import com.example.lab_practica.Daos.MascotaDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

import com.example.lab_practica.Beans.Dueno;
import com.example.lab_practica.Beans.Especie;
import com.example.lab_practica.Beans.Veterinario;

import com.example.lab_practica.Daos.DuenoDao;
import com.example.lab_practica.Daos.EspecieDao;
import com.example.lab_practica.Daos.VeterinarioDao;

@WebServlet("/MascotaServlet")
public class MascotaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String idEspecieFiltro = request.getParameter("idEspecie");


        MascotaDao mascotaDao = new MascotaDao();
        EspecieDao especieDao = new EspecieDao();
        VeterinarioDao veterinarioDao = new VeterinarioDao();
        DuenoDao duenoDao = new DuenoDao();

        ArrayList<Mascota> listaMascotas;

        if (idEspecieFiltro != null && !idEspecieFiltro.isEmpty()) {

            listaMascotas = mascotaDao.listarMascotasPorEspecie(Integer.parseInt(idEspecieFiltro));

        } else {

            listaMascotas = mascotaDao.listarMascotas();
        }

        ArrayList<Especie> listaEspecies = especieDao.listarEspecies();

        ArrayList<Veterinario> listaVeterinarios = veterinarioDao.listarVeterinarios();

        ArrayList<Dueno> listaDuenos = duenoDao.listarDuenos();

        request.setAttribute(
                "listaMascotas",
                listaMascotas);

        request.setAttribute(
                "listaEspecies",
                listaEspecies);

        request.setAttribute("listaVeterinarios", listaVeterinarios);

        request.setAttribute("listaDuenos", listaDuenos);

        if ("nuevo".equals(action)) {

            request.getRequestDispatcher("/WEB-INF/nuevaMascota.jsp").forward(request, response);

            return;
        }

        request.getRequestDispatcher("/WEB-INF/listarMascota.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        MascotaDao mascotaDao = new MascotaDao();

        if ("borrar".equals(accion)) {

            int idMascota = Integer.parseInt(request.getParameter("idMascota"));

            mascotaDao.borrar(idMascota);

        } else {

            String nombre = request.getParameter("nombre");

            int edad = Integer.parseInt(request.getParameter("edad"));

            double peso = Double.parseDouble(request.getParameter("peso"));

            int idEspecie = Integer.parseInt(request.getParameter("idEspecie"));

            int idVeterinario = Integer.parseInt(request.getParameter("idVeterinario"));

            int idDueno = Integer.parseInt(request.getParameter("idDueno"));

            Especie especie = new Especie();
            especie.setIdEspecie(idEspecie);

            Veterinario veterinario = new Veterinario();
            veterinario.setIdVeterinario(idVeterinario);

            Dueno dueno = new Dueno();
            dueno.setIdDueno(idDueno);

            Mascota mascota = new Mascota();

            mascota.setNombre(nombre);
            mascota.setEdad(edad);
            mascota.setPeso(peso);

            mascota.setEspecie(especie);
            mascota.setVeterinario(veterinario);
            mascota.setDueno(dueno);

            mascotaDao.crear(mascota);
        }

        response.sendRedirect(request.getContextPath() + "/MascotaServlet");
    }







}