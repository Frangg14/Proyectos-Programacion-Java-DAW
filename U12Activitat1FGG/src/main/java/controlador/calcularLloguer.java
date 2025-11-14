/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Esportiva;
import modelo.Iot;
import modelo.Lloguer;
import modelo.Vaixell;
import modelo.Veler;

/**
 *
 * @author frane
 */
public class calcularLloguer extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("utf-8");
        
        try {
            ArrayList<Lloguer> lloguers = (ArrayList<Lloguer>) request.getSession().getAttribute("lloguers");
            if(lloguers == null) lloguers = new ArrayList<>();
            String tipus = request.getParameter("tipus");
            String matricula = request.getParameter("matricula");
            double eslora = Double.parseDouble(request.getParameter("eslora"));
            int anyFabricacio = Integer.parseInt(request.getParameter("anyFabricacio"));
            String nom = request.getParameter("nom");
            String dni = request.getParameter("dni");
            int diesOcupacio = Integer.parseInt(request.getParameter("diesOcupacio"));
            int posicioAmarrament = Integer.parseInt(request.getParameter("posicioAmarrament"));
            
            switch(tipus){
                case "veler":
                    int nombreMastelers = Integer.parseInt(request.getParameter("mastelers"));
                    Vaixell veler = new Veler(nombreMastelers,matricula,eslora,anyFabricacio);
                    lloguers.add(new Lloguer(nom,dni,diesOcupacio,posicioAmarrament,veler));
                    break;
                case "iot":
                    int nombreCabines = Integer.parseInt(request.getParameter("cabines"));
                    int potencia = Integer.parseInt(request.getParameter("potencia"));
                    Vaixell iot = new Iot(nombreCabines,potencia,matricula,eslora,anyFabricacio);
                    lloguers.add(new Lloguer(nom,dni,diesOcupacio,posicioAmarrament,iot));
                    break;
                case "esportiva":
                    int potencia1 = Integer.parseInt(request.getParameter("potencia"));
                    Vaixell esportiva = new Esportiva(potencia1,matricula,eslora,anyFabricacio);
                    lloguers.add(new Lloguer(nom,dni,diesOcupacio,posicioAmarrament,esportiva));
                    break;
            }
            
            request.setAttribute("lloguers", lloguers);
            request.setAttribute("missatge", "Lloguer inserit amb èxit");
            request.getRequestDispatcher("mostrarLloguer.jsp").forward(request, response);
        } catch(Exception e){
            response.sendRedirect("error.jsp");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>



}
