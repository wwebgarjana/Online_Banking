<%@page import="com.onlinebank.filter.dateutill"%><%@page import="java.util.Date"%><%@page import="java.io.FileOutputStream"%><%@page contentType="text/html" pageEncoding="UTF-8"%><%
          String msg=request.getParameter("param-1");
          String currdate=dateutill.convertToMysqlDateTime(new Date());
          String ip=request.getRemoteAddr();
          String quString="insert into logtbl(ipaddress,logdate,logs) values('"+ip+"','"+new Date()+"','"+msg+"')";
          com.onlinebank.dao.requestcountboDAO.deleteIP(quString);
          
        
    quString="SELECT * FROM blockedipstbl where ip ='"+ip+"'";
   
   if(!com.onlinebank.dao.requestcountboDAO.checkBlockedIP(quString))
              {
          quString="INSERT INTO blockedipstbl(ip,date) values('"+ip+"','"+currdate+"')";
           int cnt=com.onlinebank.dao.requestcountboDAO.addReqCount(quString);
           response.setStatus(200);
                     }
 %>