/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.DDOS.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author 
 */
public class CaptchaCheck extends HttpServlet {

   
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try {
           String captchaString=request.getSession().getAttribute("captchastring").toString();
           String captcha=request.getParameter("captcha");
           int cnt=0;
           if(request.getSession().getAttribute("cnt")!=null)
           {
           
              cnt=Integer.parseInt(request.getSession().getAttribute("cnt").toString());
           
           }
           else
           {
           request.getSession().setAttribute("cnt",0);
          
           }
           
           
           if(captchaString.equalsIgnoreCase(captcha))
           {
                 //delete from blocked
                  
               String ip=request.getRemoteAddr();
               String quString="delete FROM blockedipstbl where ip ='"+ip+"'";
               com.onlinebank.dao.requestcountboDAO.deleteIP(quString);
                quString="delete FROM reqcounttbl where ip ='"+ip+"'";
                com.onlinebank.dao.requestcountboDAO.deleteIP(quString);
               request.getSession().setAttribute("cnt",0);
               System.out.println("go to user home");
               response.sendRedirect("doLogin.jsp");
           
           }
           else
           {
           
              cnt++;
              
              if(cnt>2)
              {
                  String msg=" Blocked Due to DDOS attack ";
                  String ip=request.getRemoteAddr();
               String quString="insert into logtbl(ipaddress,logdate,logs) values('"+ip+"','"+new Date()+"','"+msg+"')";
               com.onlinebank.dao.requestcountboDAO.deleteIP(quString);
                  request.getSession().setAttribute("cnt",0);
                  
                  response.sendRedirect("blocked.jsp");
              }
              else
              {
              request.getSession().setAttribute("cnt",cnt);
              response.sendRedirect("captcha.jsp");
              }
           }
           
           
        } finally {            
            out.close();
        }
    }

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

   
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
}
