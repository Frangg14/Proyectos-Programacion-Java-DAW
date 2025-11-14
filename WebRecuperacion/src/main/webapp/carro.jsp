<%-- 
    Document   : carro
    Created on : 10 jun 2024, 17:17:30
    Author     : ciclost
--%>

<%@page import="modelo.Producto"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<% ArrayList<Producto> lista = (ArrayList<Producto>) session.getAttribute("productes");
    if(lista == null) lista = new ArrayList<>();
%>
<!DOCTYPE html>
<html lang="ca">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Carro de la Compra</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
            margin: 0;
            padding: 0;
            display: flex;
            flex-direction: column;
            align-items: center;
        }

        h1 {
            color: #333;
            margin-top: 20px;
        }

        table {
            width: 80%;
            margin: 0 auto;
            border-collapse: collapse;
        }

        table,
        th,
        td {
            border: 1px solid #ccc;
        }

        th,
        td {
            padding: 10px;
            text-align: left;
        }

        th {
            background-color: #28a745;
            color: #fff;
        }

        tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        tr:hover {
            background-color: #ddd;
        }

        .container {
            width: 100%;
            max-width: 1200px;
            text-align: center;
            padding: 20px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
            background-color: #fff;
            border-radius: 8px;
            margin-top: 20px;
        }

        .button-container {
            margin-block-start: 2em;
            display: flex;
            justify-content: center;
            gap: 10px;
        }

        .button {
            padding: 10px 20px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }

        .button:hover {
            background-color: #0056b3;
        }
    </style>
</head>

<body>
    <div class="container">
        <h1>Carro de la Compra</h1>
        <table>
            <thead>
                <tr>
                    <th>Nom del Producte</th>
                    <th>Preu Unitari (€)</th>
                    <th>IVA (%)</th>
                    <th>Quantitat</th>
                    <th>Preu Total (€)</th>
                </tr>
            </thead>
            <tbody>
                <% for(Producto p : lista) { %>
                <tr>
                    <td><%= p.getNom() %></td>
                    <td><%= p.getPreuUnitari() %></td>
                    <td><%= p.getIva() %></td>
                    <td><%= p.getQuantitat() %></td>
                    <td><%= p.getPreuTotal() %></td>
                </tr>
                <% } %>
            </tbody>
        </table>
        <div class="button-container">
            <a class="button" href="index.html">Afegir producte</a>
        </div>
    </div>
</body>

</html>
