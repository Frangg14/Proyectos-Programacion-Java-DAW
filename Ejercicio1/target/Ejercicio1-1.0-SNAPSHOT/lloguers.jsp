<%-- 
    Document   : lloguers
    Created on : 3 jun 2024, 17:23:07
    Author     : ciclost
--%>

<%@page import="java.util.ArrayList"%>
<%@page import="modelo.Cotxe"%>
<%@page import="modelo.Cotxe"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    ArrayList<Cotxe> resultado = (ArrayList<Cotxe>) session.getAttribute("coches");
    if(resultado == null) resultado = new ArrayList<>();
    %>


<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lloguers</title>
    </head>
    <body>
        <table border="1">
            <tr><td>Matrícula</td><td>Model</td><td>Aire Acondicionat</td><td>Color</td><td>Preu unitari</td><td>Dies llogat</td></tr>
            <% for(Cotxe c : resultado){ %>
            <tr>
                <td><%= c.getMatricula() %></td>
                <td><%= c.getModelo() %> </td>
                <td><%= c.isAire() ? "X" : "✓" %></td>
                <td><%= c.getColor() %></td>
                <td><%= c.getPreuTotalMoneda() %></td>
                <td><%= c.getDies() %></td>
            </tr>
            <% } %>
        </table>
        <a href="index.html">Añadir coches</a>
        <a href="lloguers.jsp">Lloguer</a>
    </body>
</html>
