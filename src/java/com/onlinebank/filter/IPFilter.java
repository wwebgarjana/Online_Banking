
package com.onlinebank.filter;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class IPFilter implements Filter {
    
    private static final boolean debug = true;
    
    private FilterConfig filterConfig = null;
    
    public IPFilter() {
    }    
    
    private void doBeforeProcessing(ServletRequest request, ServletResponse response)
            throws IOException, ServletException {
        if (debug) {
            log("IPFilter:DoBeforeProcessing");
        }

       
    }    
    
    private void doAfterProcessing(ServletRequest request, ServletResponse response)
            throws IOException, ServletException {
        if (debug) {
            log("IPFilter:DoAfterProcessing");
        }

      
    }

    /**
     *
     * @param request The servlet request we are processing
     * @param response The servlet response we are creating
     * @param chain The filter chain we are processing
     *
     * @exception IOException if an input/output error occurs
     * @exception ServletException if a servlet error occurs
     */
    public void doFilter(ServletRequest request, ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {
        
       
        
        if (debug) {
            log("IPFilter:doFilter()");
        }
        
        doBeforeProcessing(request, response);
        
        Throwable problem = null;
        try {
            
            HttpServletRequest req=(HttpServletRequest) request;
            String ip=request.getRemoteAddr();
            if(req.getSession().getAttribute("cip")!=null)
            {
              ip=req.getSession().getAttribute("cip").toString();
              
                System.out.println("In filter "+ip);
            
            }
            else if(req.getParameter("ip")!=null)
            {
                ip=req.getParameter("ip");
                System.out.println("in filter if");
            
            }
            //check ip presnt in blocked list
            
            String quString="SELECT * FROM blockedipstbl where ip ='"+ip+"'";
            if(!com.onlinebank.dao.requestcountboDAO.checkBlockedIP(quString))
            {
                System.out.println("in 1st");
                //check ip present in request count table
                
                quString="SELECT * FROM reqcounttbl where ip ='"+ip+"'";
                if(com.onlinebank.dao.requestcountboDAO.checkBlockedIP(quString))
                  {
                  System.out.println("in 2nd");
                        //check for ths
                            //get req th ,time th,req cnt for ip,start time for ip                     
                     
             int ths[]= com.onlinebank.dao.requestcountboDAO.getReqTHs("select * from thersholdtbl");
             
             
             int timeTH=ths[0];
             int reqTH=ths[1];   
             
             quString="SELECT * FROM reqcounttbl where ip ='"+ip+"'";
             
             String [] details=com.onlinebank.dao.requestcountboDAO.getReqCntStartTime(quString);
             
             int reqCnt=Integer.parseInt(details[0]);
             String startDate=details[1];
             String currdate=dateutill.convertToMysqlDateTime(new Date());
             
                   if(reqCnt == reqTH && Integer.parseInt(dateutill.calculateDateTimeDiffInSecs(startDate, currdate)) <= timeTH )
                   {
                   
                      //add to blocked
                       System.out.println("in 3rd");
                       reqCnt++;
                   quString="INSERT INTO blockedipstbl(ip,date) values('"+ip+"','"+currdate+"')";
                   int cnt=com.onlinebank.dao.requestcountboDAO.addReqCount(quString);
                   if(cnt>0)
                           System.out.println("added to blocked");
                   }
                   else if(reqCnt >= reqTH && Integer.parseInt(dateutill.calculateDateTimeDiffInSecs(startDate, currdate)) >= timeTH)
                   {
                       System.out.println("in blocked");
                       quString="DELETE FROM reqcounttbl WHERE 	IP = '"+ip+"'";
                       int cnt11=com.onlinebank.dao.requestcountboDAO.deleteIP(quString);
                       if(cnt11>0)
                           System.out.println("deleted after time th");
                   
                   }
                   else
                   {
                   
                     //increase request count
                   reqCnt++; 
                    quString="UPDATE reqcounttbl SET reqCount= "+reqCnt+" WHERE iP = '"+ip+"'"; 
                    int cnt=com.onlinebank.dao.requestcountboDAO.updateReqCount(quString);
                    
                    if(cnt>0)
                        System.out.println("req cnt updated");
                   }
             
             
             
             
             
                  
                  }
                else
                {
                     String currdate=dateutill.convertToMysqlDateTime(new Date());
                  
                   //add to req count table
                    quString="INSERT INTO reqcounttbl(IP,reqCount,startdate) VALUES('"+ip+"',"+1+",'"+currdate+"')";
                    com.onlinebank.dao.requestcountboDAO.addReqCount(quString);
                    
                
                }
            
            
            
            }
            else
            {
            
                System.out.println("ip blocked");
                
              
                
            }
            
            
            chain.doFilter(request, response);
        } catch (Exception e) {
           
            System.out.println("Exception     "+e);
          e.printStackTrace();
        }
        
        doAfterProcessing(request, response);

        // If there was a problem, we want to rethrow it if it is
        // a known type, otherwise log it.
        if (problem != null) {
            if (problem instanceof ServletException) {
                throw (ServletException) problem;
            }
            if (problem instanceof IOException) {
                throw (IOException) problem;
            }
            sendProcessingError(problem, response);
        }
    }

    /**
     * Return the filter configuration object for this filter.
     */
    public FilterConfig getFilterConfig() {
        return (this.filterConfig);
    }

    /**
     * Set the filter configuration object for this filter.
     *
     * @param filterConfig The filter configuration object
     */
    public void setFilterConfig(FilterConfig filterConfig) {
        this.filterConfig = filterConfig;
    }

    /**
     * Destroy method for this filter
     */
    public void destroy() {        
    }

    /**
     * Init method for this filter
     */
    public void init(FilterConfig filterConfig) {        
        this.filterConfig = filterConfig;
        if (filterConfig != null) {
            if (debug) {                
                log("IPFilter:Initializing filter");
            }
        }
    }

    /**
     * Return a String representation of this object.
     */
    @Override
    public String toString() {
        if (filterConfig == null) {
            return ("IPFilter()");
        }
        StringBuffer sb = new StringBuffer("IPFilter(");
        sb.append(filterConfig);
        sb.append(")");
        return (sb.toString());
    }
    
    private void sendProcessingError(Throwable t, ServletResponse response) {
        String stackTrace = getStackTrace(t);        
        
        if (stackTrace != null && !stackTrace.equals("")) {
            try {
                response.setContentType("text/html");
                PrintStream ps = new PrintStream(response.getOutputStream());
                PrintWriter pw = new PrintWriter(ps);                
                pw.print("<html>\n<head>\n<title>Error</title>\n</head>\n<body>\n"); //NOI18N

                // PENDING! Localize this for next official release
                pw.print("<h1>The resource did not process correctly</h1>\n<pre>\n");                
                pw.print(stackTrace);                
                pw.print("</pre></body>\n</html>"); //NOI18N
                pw.close();
                ps.close();
                response.getOutputStream().close();
            } catch (Exception ex) {
            }
        } else {
            try {
                PrintStream ps = new PrintStream(response.getOutputStream());
                t.printStackTrace(ps);
                ps.close();
                response.getOutputStream().close();
            } catch (Exception ex) {
            }
        }
    }
    
    public static String getStackTrace(Throwable t) {
        String stackTrace = null;
        try {
            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            t.printStackTrace(pw);
            pw.close();
            sw.close();
            stackTrace = sw.getBuffer().toString();
        } catch (Exception ex) {
        }
        return stackTrace;
    }
    
    public void log(String msg) {
        filterConfig.getServletContext().log(msg);        
    }
}
