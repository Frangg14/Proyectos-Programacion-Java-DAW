<%@page import="java.util.ArrayList"%>
<%@page import="modelo.Vaixell"%>
<%@page import="modelo.Vaixell"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%  ArrayList<Vaixell> vaixell = (ArrayList<Vaixell>) request.getSession().getAttribute("vaixells");
    if (vaixell == null) {
        vaixell = new ArrayList<>();
    }


%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Simulador Vaixells</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.1/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-+0n0xVW2eSR5OomGNYDnhzAbDsOXxcvSN1TPprVMTNDbiYZCxYbOOl7+AMvyTG2x" crossorigin="anonymous">
        <style>
            input,select{
                margin-bottom: 1em;
            }
        </style>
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
        <h1 class="text-center">Simulació de lloguer del vaixell <%= request.getParameter("v") %> </h1>
        <form style="width:50%; min-width: 450px; margin: 0 auto;" method="post" action="calcularLloguer">
            <input type="hidden" name="matricula" value="<%= request.getParameter("v") %>">
            <input type="hidden" name="eslora" value="<%= request.getParameter("v") %>">
            <input type="hidden" name="anyFabricacio" value="<%= request.getParameter("v") %>">
            <input type="hidden" name="tipus" value="<%= request.getParameter("v") %>">
            <input type="hidden" name="potencia" value="<%= request.getParameter("v") %>">
            <input type="hidden" name="cabines" value="<%= request.getParameter("v") %>">
            <input type="hidden" name="mastelers" value="<%= request.getParameter("v") %>">
            <label for="nom" class="form-label">Nom: </label>
            <input class="form-control" type="text" name="nom" id="nom" placeholder="Juan García"/>
            <label for="dni" class="form-label">DNI: </label>
            <input class="form-control" type="text" name="dni" id="dni" placeholder="54434457M"/>
            <label for="diesOcupacio" class="form-label">Dies de ocupació: </label>
            <input class="form-control" type="text" name="diesOcupacio" id="diesOcupacio" placeholder="12"/>
            <label for="posicioAmarrament" class="form-label">Posició d'amarratge: </label>
            <input class="form-control" type="text" name="posicioAmarrament" id="posicioAmarrament" placeholder="45"/>
            <input class="btn btn-primary" type="submit" value="Simular" />
        </form>
    </body>
</html>
