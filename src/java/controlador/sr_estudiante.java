/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Estudiantes;

/**
 *
 * @author Aldriv
 */
public class sr_estudiante extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    Estudiantes estudiante = new Estudiantes();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet sr_estudiante</title>");
            out.println("</head>");
            out.println("<body>");
            
            
             estudiante = new Estudiantes(Integer.valueOf(request.getParameter("txt_id")),
                    request.getParameter("txt_codigo"),             
                    request.getParameter("txt_nombres"),
                    request.getParameter("txt_apellidos"),
                    request.getParameter("txt_direccion"),
                    request.getParameter("txt_telefono"),
                    request.getParameter("txt_correo"),
                    Integer.valueOf(request.getParameter("drop_sangre")),
                    request.getParameter("txt_fn"));
           
            
            if ("crear".equals(request.getParameter("btn_crear"))){
                 if (estudiante.crear()>0){
                     response.sendRedirect("estudiantes.jsp");
                 }else{
                     out.println("<p> error en la ejecucion.</p>");
                 }
            }
            
            if ("actualizar".equals(request.getParameter("btn_actualizar"))){
                 if (estudiante.actualizar()>0){
                     response.sendRedirect("estudiantes.jsp");
                 }else{
                     out.println("<p> error en la ejecucion.</p>");
                 }
            }
            if ("borrar".equals(request.getParameter("btn_borrar"))){
                 if (estudiante.borrar()>0){
                     response.sendRedirect("estudiantes.jsp");
                 }else{
                     out.println("<p> error en la ejecucion.</p>");
                 }
            }
            out.println("</body>");
            out.println("</html>");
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
