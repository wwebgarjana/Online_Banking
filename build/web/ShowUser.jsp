<%@page import="com.onlinebank.userBO"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java" import="java.sql.*,java.util.*,com.onlinebank.BankCommons" errorPage="" %>
<%
//java Code

String uname = (String)session.getAttribute("cust_name");
String sql = "SELECT uname, upass, sec_question, answer, address, email, mobile FROM user_details";
System.out.println(sql);
ArrayList<userBO> one = BankCommons.getAccountDetailsByName1(sql);
//System.out.println(one);
int size = one.size();
if(size < 1) {
	response.sendRedirect("noAcc.jsp");
}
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
<td width="160" >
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
    <td colspan="2" style="padding:20px;line-height:20px;">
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
          <th colspan="5" bgcolor="#333333" scope="col"><font color="#FFFFFF">Following are the Repost of Your Acount(s). </font></th>
        </tr>
        <tr>
          <td colspan="5">&nbsp;</td>
          </tr>
        <tr>
          <td bgcolor="#2175BC"><div align="center" class="style2">User Name. </div></td>
          <td bgcolor="#2175BC"><div align="center" class="style2">Password</div></td>
          <td bgcolor="#2175BC"><div align="center" class="style2">Question</div></td>
          <td bgcolor="#2175BC"><div align="center" class="style2">Answer</div></td>
          <td bgcolor="#2175BC"><div align="center" class="style2">Address</div></td>
           <td bgcolor="#2175BC"><div align="center" class="style2">Email</div></td>
            <td bgcolor="#2175BC"><div align="center" class="style2">Mobil</div></td>
        </tr>
		<%
		ListIterator<userBO> iterator=one.listIterator();
                
                while(iterator.hasNext())
                                       {
                    userBO u=iterator.next();
		%>
        <tr>
          <td><div align="center"><%= u.getUname() %></div></td>
          <td><div align="center"><%= u.getUpass() %></div></td>
          <td><div align="center"><%= u.getSec_question() %></div></td>
          <td><div align="center"><%= u.getAnswer() %></div></td>
          <td><div align="center"><%= u.getAddress() %></div></td>
          <td><div align="center"><%= u.getEmail() %></div></td>
          <td><div align="center"><%= u.getMobile() %></div></td>
          
        </tr>
		<% } %>
        <tr>
          <td>&nbsp;</td>
          <td>&nbsp;</td>
          <td>&nbsp;</td>
          <td>&nbsp;</td>
          <td>&nbsp;</td>
          <td>&nbsp;</td>
           <td>&nbsp;</td>
        </tr>
        <tr>
          <td width="20%">&nbsp;</td>
          <td width="20%">&nbsp;</td>
          <td width="45%">&nbsp;</td>
          <td width="20%">&nbsp;</td>
          <td width="20%">&nbsp;</td>
           <td width="50%">&nbsp;</td>
            <td width="14%">&nbsp;</td>
        </tr>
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
