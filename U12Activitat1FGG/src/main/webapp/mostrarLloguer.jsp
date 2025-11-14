<%@page import="modelo.Lloguer"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%  ArrayList<Lloguer> lloguers = (ArrayList<Lloguer>) request.getSession().getAttribute("lloguers");
    if (lloguers == null) {
        lloguers = new ArrayList<>();
    }   
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lloguer</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.1/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-+0n0xVW2eSR5OomGNYDnhzAbDsOXxcvSN1TPprVMTNDbiYZCxYbOOl7+AMvyTG2x" crossorigin="anonymous">
    </head>
    <body>
        <nav class="navbar navbar-light bg-light justify-content-end">
            <ul class="nav justify-content-end ">
                <li class="nav-item">
                    <a class="nav-link active" aria-current="page" href="index.html">Alta de vaixells</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="llistaVaixells.jsp">Llista de vaixells</a>
                </li>
            </ul>
        </nav>
        <h1>Resultat de la simulació</h1>
        <%
            for (Lloguer l: lloguers) {
        %>
        <p><strong>Nom del client: </strong><%= l.getNomClient() %></p>
        <p><strong>DNI del client: </strong><%= l.getDniClient() %></p>
        <p><strong>Dies d'ocupació: </strong><%= l.getDiesOcupacio() %> </p>
        <p><strong>Posició d'amarratge: </strong><%= l.getPosicioAmarrament() %> </p>
        <p><strong>Dades del vaixell: </strong> <%= l.getVaixell() %> </p><br>
        
        <p><strong>Factor del vaixell: </strong><%= l.getVaixell().getFactor() %> </p>
        <h1>PREU TOTAL A PAGAR <mark><%= l.getPreuLloguer()%>€</mark></h1>
            <% } %>
    </body>
</html>
