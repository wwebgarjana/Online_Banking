<%-- 
    Document   : AjaxTimer
    Created on : Oct 11, 2013, 9:55:59 AM
    Author     : PDG001
--%>


<%@page import="java.util.Date"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.servletsuite.com/servlets/ajaxtimertag" prefix="a" %> 
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        
        <script language="JavaScript" src="../js/cjajax.js"></script> 
        <script language="JavaScript"> 
            function myHandler(txt, xmlDoc) 
            { 
            document.getElementById("time").innerHTML=txt;
            } 
        </script>

    </head>
    <body>
        <h1>Hello World!</h1>
        <% 
        Date d=new Date();
        //CapturePackets
        %>
        <%session.setAttribute("starttime", d.getTime());%>
        <a:AjaxTimer id="i1" url="newContent.jsp" timeout="1" handler="myHandler"></a:AjaxTimer>
        
        <div id="time"></div>
    </body>
</html>
