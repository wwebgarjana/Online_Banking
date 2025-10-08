
package com.DDOS.Controller;

import com.DDOS.dao.SourceCheckandCountDao;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class TestController extends HttpServlet {

    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try 
        {
          
            SourceCheckandCountDao sccdao=new SourceCheckandCountDao();
            int failcount=0;
            String queidstr=request.getSession().getAttribute("queid").toString();
            String Correctanswer=request.getSession().getAttribute("answer").toString();
            String curranswer=request.getParameter("curranswer");
             String ipadd=request.getRemoteAddr();
            int queid=Integer.parseInt(queidstr);
            String Url="http://"+request.getLocalAddr()+":8084/OnlineBanking/doLogin.jsp";
            
            
            System.out.println("curranswer  "+curranswer);
            if(!curranswer.equalsIgnoreCase(""))
            {
               
               String ip=request.getRemoteAddr();
   String quString="delete FROM blockedipstbl where ip ='"+ip+"'";
   
                com.onlinebank.dao.requestcountboDAO.deleteIP(quString);
                
                quString="delete FROM reqcounttbl where ip ='"+ip+"'";
                com.onlinebank.dao.requestcountboDAO.deleteIP(quString);
                
                request.getSession().setAttribute("failcounter", 0);
                request.getSession().setAttribute("Question", 0);
                
                Url="http://"+request.getLocalAddr()+":8084/OnlineBanking/doLogin.jsp";
                response.sendRedirect(Url);
                System.out.println("IPaddress :"+ipadd);
            }
            else
            {
                if (request.getSession().getAttribute("failcounter") != null && request.getSession().getAttribute("failcounter") != "") 
                {
                    failcount=Integer.parseInt(request.getSession().getAttribute("failcounter").toString());
                    if(failcount>=2)
                    {
                 
                        System.out.print("Fail count >3 ");
                        request.getSession().setAttribute("failcounter", 0);
                        request.getSession().setAttribute("Question", 0);
                        
                       
                        System.out.println("For captcha");
                        
                        response.sendRedirect("captcha.jsp");
                    }
                    else
                    {
                        failcount++;
                        System.out.print("Fail count ="+failcount);
                        request.getSession().setAttribute("failcounter", failcount);
                        response.sendRedirect("generateQuestion");
                        
                    }
                }
                else
                {
                    request.getSession().setAttribute("failcounter", 1);
                    System.out.print("Fail count ="+1);
                    response.sendRedirect("generateQuestion");
                    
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
    }
}
