<%-- 
    Document   : index
    Created on : 16 mar 2023, 13:28:06
    Author     : jmas
--%>

<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="model.Persona"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<% ArrayList<Persona> persones = (ArrayList<Persona>) session.getAttribute("persones");
    if (persones == null) {
        persones = new ArrayList<>();
    } %>
<!DOCTYPE html>
<html lang="ca">
    <head>
        <meta charset=UTF-8">
        <title>Persones en llista</title>
    </head>
    <body>
        <h1>Llista de persones</h1>
        <p><a href="afegir.html">Afegir persona</a></p>
        <table border="1">
            <tr><td>Codi</td><td>Nom</td><td>Cognoms</td><td>Naixement</td><td colspan="2"></td></tr>
            <% for (Persona p : persones) {%>
            <tr>
                <td><%= p.getCodi()%></td>
                <td><%= p.getNom()%></td>
                <td><%= p.getCognoms()%></td>
                <td><%= p.getDataNaixement().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"))%></td>
                <td><a href="editar.jsp?id=<%= p.getCodi() %>">editar</a></td>
                <td><a href="EliminarPersona?id=<%= p.getCodi() %>">eliminar</a></td>
            </tr>
            <% }%>
        </table>
        <p>S'han trobat <%= persones.size()%> persones.</p> 

    </body>
</html>
