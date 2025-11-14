<%-- 
    Document   : index
    Created on : 2 abr 2024, 12:22:07
    Author     : frane
--%>

<%@page import="java.util.ArrayList"%>
<%@page import="modelo.Persona"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    ArrayList<Persona> resultado = (ArrayList<Persona>) session.getAttribute("personas");
    if(resultado == null) resultado = new ArrayList<>();
    %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Personas en la lista</title>
    </head>
    <body>
        <h1>Lista de personas</h1>
        <table border="1">
            <tr><td>Código</td><td>Nombre</td><td>Apellidos</td><td>Edad</td><td colspan="2"></td></tr>
            <% for(Persona p : resultado){ %>
            <tr>
                <td><%= p.getCodigo() %></td>
                <td><%= p.getNombre() %></td>
                <td><%= p.getApellidos() %></td>
                <td><%= p.getEdad() %></td>
                <td><a href="Editar?codigo=<%= p.getCodigo() %>">Editar</a></td>
                <td><a href="Eliminar?codigo=<%= p.getCodigo() %>">Borrar</a></td>
            </tr>
                <%}%>
        </table>
        <p>Se han encontrado <%= resultado.size() %> personas.</p>
        <p><a href="alta.html">Volver a dar alta.</a></p>
        <p><a href="Logout">Cerrar sesión</a></p>
    </body>
</html>
