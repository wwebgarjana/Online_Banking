<%@page contentType="text/html" pageEncoding="UTF-8"%><!DOCTYPE html>
<%
String ip=request.getParameter("ip");
String quString="delete  FROM blockedipstbl where ip ='"+ip+"'";
com.onlinebank.BankCommons.update(quString);
response.sendRedirect("Blockuser.jsp");
%>
