<%-- 
    Document   : editar
    Created on : 17 mar 2023, 10:39:04
    Author     : acliv
--%>

<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="model.Persona"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    try {
        ArrayList<Persona> persones = (ArrayList<Persona>) session.getAttribute("persones");
        if (persones == null) {
            persones = new ArrayList<>();
        }
        Integer codi = Integer.valueOf(request.getParameter("id"));
        int indexAEditar = persones.indexOf(new Persona(codi, "", "", null));
        if (indexAEditar < 0) {
            throw new Exception("Persona inexistent");
        }
        Persona p = persones.get(indexAEditar);

%>
<!DOCTYPE html>
<html lang="ca">
    <head>
        <title>Editar persona</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            input{
                display:block;
            }
            #editar{
                margin-block: 1em;
            }
        </style>
    </head>
    <body>
        <h1>Editar persona</h1>
        <form method="POST" action="EditarPersona">
            <label for="codi" >Codi </label>
            <input value="<%= p.getCodi() %>" type="text" id="codi" name="codi" required="required" readonly="readonly" />
            <label for="nom">Nom: </label>
            <input value="<%= p.getNom() %>" type="text" id="nom" name="nom" required="required" autofocus="autofocus" />
            <label for="cognoms">Cognoms: </label>
            <input value="<%= p.getCognoms() %>" type="text" id="cognoms" name="cognoms" required="required" />
            <label for="naixement">Data naixement: </label>
            <input value="<%= p.getDataNaixement().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) %>" type="date" id="naixement" name="naixement" required="required" />
            <input type="submit" name="editar" id="editar" value="Editar" />
        </form>
    </body>
</html>
<%
        } catch (Exception e) {
        response.sendRedirect("error.jsp");
    }
%>
