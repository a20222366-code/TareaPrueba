<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
  <title>Listado de Mascotas</title>
</head>
<body>

<h1>Listado de Mascotas</h1>

<%--Boton para crear nueva mascota--%>
<a href="${pageContext.request.contextPath}/MascotaServlet?action=nuevo">
  <button>Nueva Mascota</button>
</a>

<br><br>

<%--Filtro--%>
<form method="get"
      action="${pageContext.request.contextPath}/MascotaServlet">

  Filtrar por especie:

  <select name="idEspecie">

    <option value="">
      Todas las especies
    </option>

    <c:forEach var="e"
               items="${listaEspecies}">

      <option value="${e.idEspecie}">
          ${e.nombre}
      </option>

    </c:forEach>

  </select>

  <button type="submit">
    Filtrar
  </button>

</form>

<br>


<%--Listado--%>

<table border="1">

  <thead>
  <tr>
    <th>ID</th>
    <th>Nombre</th>
    <th>Edad</th>
    <th>Peso</th>
    <th>Especie</th>
    <th>Veterinario</th>
    <th>Dueño</th>
    <th>Acciones</th>
  </tr>
  </thead>

  <tbody>

  <c:forEach var="m" items="${listaMascotas}">

    <tr>

      <td>${m.idMascota}</td>

      <td>${m.nombre}</td>

      <td>${m.edad}</td>

      <td>${m.peso}</td>

      <td>${m.especie.nombre}</td>

      <td>${m.veterinario.nombre}</td>

      <td>${m.dueno.nombre}</td>

      <td>

        <form method="post"
              action="${pageContext.request.contextPath}/MascotaServlet">

          <input type="hidden"
                 name="accion"
                 value="borrar">

          <input type="hidden"
                 name="idMascota"
                 value="${m.idMascota}">

          <button type="submit">
            Borrar
          </button>

        </form>

      </td>

    </tr>

  </c:forEach>

  </tbody>

</table>

</body>
</html>