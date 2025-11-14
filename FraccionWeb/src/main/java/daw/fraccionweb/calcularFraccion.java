/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package daw.fraccionweb;

import daw.fraccion.Fraccion;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author jmas
 */
public class calcularFraccion extends HttpServlet {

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
        try (PrintWriter out = response.getWriter()) {
            //Aunque aquí no hay problema, debemos indicar que la petición se recibe con caracteres UTF-8
            request.setCharacterEncoding("utf-8");
            // El siguiente paso es recibir los datos del formulario y validar su corrección (try-catch)
            String mensaje = "OK";
            try{
                String operacion; String strOp;
                int numerador1, denominador1, numerador2, denominador2, numeradorSolucion, denominadorSolucion;
                numerador1 = Integer.parseInt(request.getParameter("numerador1"));
                denominador1 = Integer.parseInt(request.getParameter("denominador1"));
                numerador2 = Integer.parseInt(request.getParameter("numerador2"));
                denominador2 = Integer.parseInt(request.getParameter("denominador2"));
                
                operacion = request.getParameter("operacion");
                
                // Creamos las fracciones y operamos
                Fraccion f1 = new Fraccion(numerador1,denominador1);
                Fraccion f2 = new Fraccion(numerador2, denominador2);
                Fraccion resultado;
                switch(operacion){
                    case "suma":
                        resultado = f1.mas(f2); strOp = "+"; break;
                    case "resta":
                        resultado = f1.menos(f2); strOp = "-"; break;
                    case "multiplicacion":
                        resultado = f1.por(f2); strOp = "x"; break;
                    case "division":
                        resultado = f1.entre(f2); strOp = "÷" ; break;
                    default:
                        throw new Exception();
                }
                
                numeradorSolucion = resultado.simplificar().getNumerador();
                denominadorSolucion = resultado.simplificar().getDenominador();
                
                if(denominador1 == 0 || denominador2 == 0 || denominadorSolucion == 0){
                    throw new Exception();
                }
                
                request.setAttribute("operador", strOp);
                
                request.setAttribute("numerador1", numerador1);
                request.setAttribute("denominador1", denominador1);
                
                request.setAttribute("numerador2", numerador2);
                request.setAttribute("denominador2", denominador2);
                
                request.setAttribute("numeradorS", numeradorSolucion);
                request.setAttribute("denominadorS", denominadorSolucion);
                
                
                
                
            }
            catch(Exception e){
                mensaje = "Error, datos incorrectos o división entre cero";
            }
            // Establecemos un atributo en el "request" con el mensaje
            request.setAttribute("mensaje", mensaje);
            request.getRequestDispatcher("solucion.jsp").forward(request, response);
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
