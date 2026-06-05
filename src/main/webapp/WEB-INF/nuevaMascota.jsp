<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Nueva Mascota</title>
</head>
<body>

<h1>Nueva Mascota</h1>

<form method="post"
      action="${pageContext.request.contextPath}/MascotaServlet">

    Nombre:
    <input type="text" name="nombre" required>
    <br><br>

    Edad:
    <input type="number" name="edad" required>
    <br><br>

    Peso (kg):
    <input type="number" step="0.01" name="peso" required>
    <br><br>

    Especie:
    <select name="idEspecie">

        <c:forEach var="e" items="${listaEspecies}">
            <option value="${e.idEspecie}">
                    ${e.nombre}
            </option>
        </c:forEach>

    </select>

    <br><br>

    Veterinario:
    <select name="idVeterinario">

        <c:forEach var="v" items="${listaVeterinarios}">
            <option value="${v.idVeterinario}">
                    ${v.nombre}
            </option>
        </c:forEach>

    </select>

    <br><br>

    Dueño:
    <select name="idDueno">

        <c:forEach var="d" items="${listaDuenos}">
            <option value="${d.idDueno}">
                    ${d.nombre}
            </option>
        </c:forEach>

    </select>

    <br><br>

    <button type="submit">
        Guardar
    </button>


</form>

<br>

<a href="${pageContext.request.contextPath}/MascotaServlet">
    <button type="button">
        Cancelar
    </button>
</a>

</body>
</html>