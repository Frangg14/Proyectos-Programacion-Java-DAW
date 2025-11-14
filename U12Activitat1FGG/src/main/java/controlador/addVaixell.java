/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import modelo.Esportiva;
import modelo.Iot;
import modelo.Vaixell;
import modelo.Veler;
public class addVaixell extends HttpServlet {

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
            ArrayList<Vaixell> vaixells = (ArrayList<Vaixell>) request.getSession().getAttribute("vaixells");
            if(vaixells == null) vaixells = new ArrayList<>();
            String matricula = request.getParameter("matricula");
            double eslora = Double.parseDouble(request.getParameter("eslora"));
            int anyFabricacio = Integer.parseInt(request.getParameter("anyFabricacio"));
            String tipus = request.getParameter("tipus");
            
            switch(tipus){
                case "veler":
                    //ArrayList<Veler> velers = (ArrayList<Veler>) request.getSession().getAttribute("vaixells");
                    //if(vaixells == null) vaixells = new ArrayList<>();
                    int nombreMastelers = Integer.parseInt(request.getParameter("mastelers"));
                    vaixells.add(new Veler(nombreMastelers,matricula,eslora,anyFabricacio));
                    break;
                case "iot":
                    //ArrayList<Iot> iots = (ArrayList<Iot>) request.getSession().getAttribute("vaixells");
                    //if(iots == null) iots = new ArrayList<>();
                    int nombreCabines = Integer.parseInt(request.getParameter("cabines"));
                    int potencia = Integer.parseInt(request.getParameter("potencia"));
                    vaixells.add(new Iot(nombreCabines,potencia,matricula,eslora,anyFabricacio));
                    break;
                case "esportiva":
                    //ArrayList<Esportiva> esportives = (ArrayList<Esportiva>) request.getSession().getAttribute("vaixells");
                    //if(esportives == null) esportives = new ArrayList<>();
                    int potencia1 = Integer.parseInt(request.getParameter("potencia"));
                    vaixells.add(new Esportiva(potencia1,matricula,eslora,anyFabricacio));
                    break;
            }
            
            request.getSession().setAttribute("vaixells", vaixells);
            request.setAttribute("missatge", "Vaixell inserit amb èxit");
            request.getRequestDispatcher("llistaVaixells.jsp").forward(request, response);
            
        } catch (Exception e){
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
