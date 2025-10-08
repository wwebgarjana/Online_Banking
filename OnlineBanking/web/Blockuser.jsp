<%@page import="com.DDOS.bo.blockedIPBo"%>
<%@page import="com.onlinebank.userBO"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java" import="java.sql.*,java.util.*,com.onlinebank.BankCommons" errorPage="" %>
<%
//java Code

String uname = (String)session.getAttribute("cust_name");
String sql = "SELECT * from blockedipstbl";
System.out.println(sql);
ArrayList<blockedIPBo> one = BankCommons.getBlockedIPDetails(sql);
//System.out.println(one);
int size = one.size();

%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<title>Online Bank</title>
<link href="css/menu.css" rel="stylesheet" type="text/css" />
<link href="css/main.css" rel="stylesheet" type="text/css" />
<style type="text/css">
<!--
html,body{
    background-image: url(images/img.gif);
}
.style2 {color: #FFFFFF; font-weight: bold; }
</style>
</head>

<body>
<table width="1006" height="604" border="1" align="center" cellpadding="0" cellspacing="0" style="font-weight:normal; background-color:#FFFFFF">
  <tr>
    <th colspan="3" scope="col" style="height:90px; background-color:#2175bc;"><object classid="clsid:D27CDB6E-AE6D-11cf-96B8-444553540000" codebase="http://download.macromedia.com/pub/shockwave/cabs/flash/swflash.cab#version=7,0,19,0" width="900" height="90">
      <param name="movie" value="images/banks.swf" />
      <param name="quality" value="high" />
      <embed src="images/banks.swf" quality="high" pluginspage="http://www.macromedia.com/go/getflashplayer" type="application/x-shockwave-flash" width="900" height="90"></embed>
    </object></th>
  </tr>
  <tr>
    <td colspan="3">&nbsp;</td>
  </tr>
  <tr>
<td width="252" >
<div id="ddblueblockmenu">
  <div class="menutitle">Account Operations</div>
  <ul>
    <li><a href="Adminmain.jsp">Welcome,&nbsp;<%= (String)session.getAttribute("cust_name")%></a></li>
     <li><a href="ShowUser.jsp">Show User</a></li>
        <li><a href="AdminViewLog.jsp">View Log</a></li>
          <li><a href="Blockuser.jsp">Block User</a></li>
	<li><a href="Admin_ViewReport.jsp">View Report</a></li>
	<li><a href="logOff.jsp">LogOut</a></li>
  </ul>
  <div class="menutitle">&nbsp;</div>
</div>

<p>&nbsp;</p>
<p>&nbsp;</p>
<p>&nbsp;</p>
<p>&nbsp;</p>	</td>
    <td width="748" colspan="2" style="padding:20px;line-height:20px;">
	<div class="box1">
	<marquee>
	<h2><font color="#FF0000">IDS Banking System .</font></h2>
	</marquee>
	</div>
	<br/>
	<br/>
	<form id="form1" name="form1" method="post" action="ShowUser.jsp">
	  <table width="96%" border="0" align="center" cellpadding="2" cellspacing="2">
        <tr>
            <th colspan="2" width="125%" bgcolor="#333333" scope="col"><font color="#FFFFFF">Following are the Repost of Your Acount(s). </font></th>
        </tr>
              
   <% 

     if(size!=0)
               {
    %>
       
              <tr>
                  
            <td>IP</td><td>Date</td><td>Unblock</td>
          </tr>
		<%
		ListIterator<blockedIPBo> iterator=one.listIterator();
                
                while(iterator.hasNext())
                                       {
                    blockedIPBo u=iterator.next();
		%>
                
                
                <td><%= u.getIp() %></td><td><%= u.getDate() %></td><td><a href="unblockip.jsp?ip=<%= u.getIp() %>">Unblock</a></td>
                
                
		<% } %>
                
               



                   <%        
                                      }
                  else
                     {%>
                     <td colspan="3">No Records Found.........</td>
                  
                  <%   }%>
      </table>
      </form>
	</td>
  </tr>
  <tr style="height:30px;">
    <td colspan="3" style="background-color:#2175bc;">&nbsp;</td>
  </tr>
</table>
</body>

</html>
