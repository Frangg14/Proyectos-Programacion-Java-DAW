<%-- 
    Document   : solucion
    Created on : 25 may. 2021, 16:06:50
    Author     : jmas 
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Solución a la operación</title>
        <link rel="stylesheet" href="estilos.css"/>
    </head>
    <body>
        <h1>Solución a la operación realizada</h1>
        <%
            if (!request.getAttribute("mensaje").equals("OK"))
                out.println("<h2 class=\"alerta\">" + request.getAttribute("mensaje") + "</h2>");
            else {
        %>

        <div class="fracciones">
            <span class="fraccion">
                <span class="numerador"><%= request.getAttribute("numerador1")%></span>
                <span class="denominador"><%= request.getAttribute("denominador1")%></span>
            </span>

            <span class="fraccion"> <%= request.getAttribute("operador")%> </span>

            <span class="fraccion">
                <span class="numerador"><%= request.getAttribute("numerador2")%></span>
                <span class="denominador"><%= request.getAttribute("denominador2")%></span>
            </span>

            <span class="fraccion"> = </span>

            <span class="fraccion">
                <span class="numerador"><%= request.getAttribute("numeradorS")%></span>
                <span class="denominador"><%= request.getAttribute("denominadorS")%></span>
            </span>
        </div>
        <%
            }
        %>
        <div style="margin-top: 3em;"> 
            <a href="index.html">Inicio</a>
        </div>
    </body>
</html>
