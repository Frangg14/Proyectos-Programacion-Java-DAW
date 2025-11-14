<%-- 
    Document   : resultats
    Created on : 27 may 2024, 20:33:41
    Author     : jmas
--%>

<%@page import="java.util.ArrayList"%>
<%@page import="modelo.Figura"%>
<%@page import="modelo.Figura"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    ArrayList<Figura> listaFiguras = (ArrayList<Figura>) request.getSession().getAttribute("lista");
        if (listaFiguras == null) {
            listaFiguras = new ArrayList<>();
            request.getSession().setAttribute("lista", listaFiguras);
        }
    %>
<!DOCTYPE html>
<html lang="ca">
<head>
    <meta charset="utf-8">
    <title>Taula de Figures Geomètriques</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            margin: 0;
            padding: 20px;
        }

        h1 {
            color: #333333;
        }

        table {
            border-collapse: collapse;
            width: 100%;
            background-color: #ffffff;
            border: 1px solid #dddddd;
            border-radius: 5px;
            box-shadow: 0px 2px 5px rgba(0, 0, 0, 0.1);
        }

        th, td {
            padding: 10px;
            text-align: center;
        }

        th {
            background-color: #f2f2f2;
            font-weight: bold;
            text-transform: uppercase;
        }

        tr:nth-child(even) {
            background-color: #f9f9f9;
        }

        tr:hover :not(th){
            opacity: 70%;
        }
    </style>
</head>
<body>
    <h1>Taula de Figures Geomètriques</h1>

    <table>
        <tr>
            <th>Figura</th>
            <th>Perímetre</th>
            <th>Àrea</th>
            <th>Color</th>
        </tr>
        <% for(Figura f: listaFiguras){ %>
        <tr>
            <td><%= f.toString() %></td>
            <td><%= f.getPerimetre() %></td>
            <td><%= f.getArea() %></td>
            <td style="background-color: <%= f.getColor() %>;"></td>
        </tr>
        <% } %>
    </table>
</body>
</html>

