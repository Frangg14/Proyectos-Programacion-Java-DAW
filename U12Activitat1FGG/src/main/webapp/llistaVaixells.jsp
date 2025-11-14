<%@page import="modelo.Esportiva"%>
<%@page import="modelo.Veler"%>
<%@page import="modelo.Iot"%>
<%@page import="java.util.ArrayList"%>
<%@page import="modelo.Vaixell"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%  ArrayList<Vaixell> vaixell = (ArrayList<Vaixell>) request.getSession().getAttribute("vaixells");
    if (vaixell == null) {
        vaixell = new ArrayList<>();
    }   

%>
<!DOCTYPE html>
<html lang="es">
<head>
 <meta charset="UTF-8">
 <meta name="viewport" content="width=device-width, initial-scale=1.0">
 <title>Llista de vaixells</title>
 <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.1/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-+0n0xVW2eSR5OomGNYDnhzAbDsOXxcvSN1TPprVMTNDbiYZCxYbOOl7+AMvyTG2x" crossorigin="anonymous">
 <style>
     
table {
  width: 100%;
  border-collapse: collapse;
  border: 1px solid #ddd;
}

th {
  background-color: #f2f2f2;
  padding: 8px;
  text-align: left;
  border: 1px solid #ddd;
}

td {
  padding: 8px; 
  text-align: left; 
  border: 1px solid #ddd;
}

tr:nth-child(even) {
  background-color: #f9f9f9;
}

a {
  color: #007bff;
  text-decoration: none;
}

a:hover {
  text-decoration: underline;
}

</style>
</head>
    <body>
        <h2>${missatge}</h2>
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
        <table border="1">
            <tr>
                <td>Tipus</td>
                <td>Matrícula</td>
                <td>Eslora</td>
                <td>Any Fabricació</td>
                <td>Potència</td>
                <td>Cabines</td>
                <td>Mastelers</td>
                <td>Opcions</td>
            </tr>
              <%
            for (Vaixell v : vaixell) {
              %>
              <tr>
                <td><%= v.getClass().getSimpleName() %></td>
                <td><%= v.getMatricula() %></td>
                <td><%= v.getEslora() %></td>
                <td><%= v.getAnyFabricacio() %></td>
                <td><%= (v instanceof Esportiva) ? ((Esportiva)v).getPotencia() : "-" %></td>
                <td><%= (v instanceof Iot) ? ((Iot)v).getNombreCabines() : "-" %></td>
                <td><%= (v instanceof Veler) ? ((Veler)v).getNombreMastelers() : "-"%></td>
                <td><a href="simulador.jsp?v=<%= v.getMatricula() %>">Simular lloguer</a></td>
              </tr>
                <% } %>
        </table>
    </body>
</html>
