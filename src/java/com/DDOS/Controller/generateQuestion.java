/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.DDOS.Controller;

import com.DDOS.dao.TuringTestDao;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author PDG001
 */
public class generateQuestion extends HttpServlet {


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try 
        {
            
            int queno=0;
            String pastURL="";
            try
            {
                pastURL=request.getParameter("Acturl1");
            }
            catch(Exception e)
            {
                System.out.println("Exception "+e);
            }
            out.print(pastURL);
            try
                {
            if(!pastURL.equals("") && pastURL!=null)
            {
                try
                {
                request.getSession().setAttribute("pastURL", pastURL);
                }
                catch(Exception e)
                {
                    System.out.println("ssds dfd :"+e);
                }
            }
                }
            catch(Exception e)
            {
                System.out.println("Exception dfdfd :"+e);
            }
            
            out.print(pastURL);
            
            
            if (request.getSession().getAttribute("Question") != null && request.getSession().getAttribute("Question") != "") 
            {
                queno=Integer.parseInt(request.getSession().getAttribute("Question").toString());
                queno++;
                request.getSession().setAttribute("Question", queno);
            }
            else
            {
                request.getSession().setAttribute("Question", 1);
            }
            
            
            if(queno>=3)
            {
                //request.getSession().setAttribute("Question", 1);
                
            }
            out.print(pastURL);
            if(queno==0)
            {
                request.getSession().setAttribute("failcounter", 0);
            }
            
            //request.getSession().setAttribute("failcounter", 0);
            TuringTestDao ttdao=new TuringTestDao();
            int prev=0;
            String queidstr="0";
            if (request.getSession().getAttribute("prev") != null && request.getSession().getAttribute("prev") != "") 
            {
                prev=Integer.parseInt(request.getSession().getAttribute("queid").toString());
                request.getSession().setAttribute("queid", prev);
            }
            else
            {
                prev=0;
            }
            
            out.print(pastURL);
            int queid=ttdao.getQuestionId(prev);
            Date d=new Date();
            request.getSession().setAttribute("starttime", d.getTime());
            response.sendRedirect("jsp/TuringTest.jsp?qid="+queid);
            out.print(pastURL);
            
            
            
        } 
        finally 
        {            
            out.close();
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP
     * <code>GET</code> method.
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
     * Handles the HTTP
     * <code>POST</code> method.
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
