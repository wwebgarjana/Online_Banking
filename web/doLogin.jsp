<%@page import="java.text.SimpleDateFormat"%>
<%@page contentType="text/html; charset=iso-8859-1" language="java" import="java.sql.*,com.onlinebank.BankCommons" errorPage="" %>
<%

//check for blocked

   String ip=request.getRemoteAddr();
   String quString="SELECT * FROM blockedipstbl where ip ='"+ip+"'";
   if(!com.onlinebank.dao.requestcountboDAO.checkBlockedIP(quString))
        {
if(session.getAttribute("cust_name")==null)
       {
    
    
    


  java.util.Date d2=new java.util.Date();
     SimpleDateFormat sdfDestination1 = new SimpleDateFormat("yyyy-MM-dd");
            String currdate1 = sdfDestination1.format(d2);
String uname = request.getParameter("username");
String password = request.getParameter("password");
String sql1 = "SELECT uname FROM user_details WHERE uname ='"+uname+"'" +" and faildate='"+currdate1+"'"+" and failcount > 3";
if(!BankCommons.checkBlockedUser(sql1))
{    
//java Code

String sql = "SELECT uname, upass FROM user_details WHERE uname ='"+uname+"' AND upass = '"+password+"'";
//System.out.println(sql);
boolean ck = BankCommons.checkUser(sql);
boolean ck1=false;
if(ck == true ){
    //check for blocked
    String date="";
    String failcnt="";
    
    
       
	session.setAttribute("cust_name",uname);
}else {
    
     HttpSession sess=request.getSession();
            if(sess.getAttribute("failcounter")==null){
                sess.setAttribute("failcounter", "0");
            }
     
      String failcounter=sess.getAttribute("failcounter").toString();
            int failctint=Integer.parseInt(failcounter);
            failctint++;
             java.util.Date d1=new java.util.Date();
             boolean flag11=false;
             SimpleDateFormat sdfDestination = new SimpleDateFormat("yyyy-MM-dd");
            String currdate = sdfDestination.format(d1);
            
          //update fail info
            System.out.print("in else");
            String updateQuery="UPDATE user_details SET faildate ='"+currdate+"'"+",failcount ="+failctint+ " WHERE uname ='"+uname+"'";
            BankCommons.updateFailCount(updateQuery);
            
             sess.setAttribute("failcounter", failctint);
             request.getSession().setAttribute("msg", "Invalid username or password");
	     response.sendRedirect("index.jsp");
}
}
else
       {
System.out.println("invalid");
 request.getSession().setAttribute("msg", "Your account is blocked");
response.sendRedirect("index.jsp");

}
}
else
       {
    
    String uname=session.getAttribute("cust_name").toString();

%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<title>IDS Banking </title>
<link href="css/menu.css" rel="stylesheet" type="text/css" />
<link href="css/main.css" rel="stylesheet" type="text/css" />
<style type="text/css">
<!--
html,body{
    background-image: url(images/img.gif);
}
</style>
</head>

<body>
<table width="1026" height="600" border="1" align="center" cellpadding="0" cellspacing="0" style="font-weight:normal; background-color:#FFFFFF">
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
<td width="468" >
<div id="ddblueblockmenu">
  <div class="menutitle">Account Operations</div>
  <ul>
    <li><a href="main.jsp">Welcome,&nbsp;<%= uname %></a></li>
    <li><a href="Attack.jsp">Attack</a></li>
    <li><a href="account.jsp">Create Account</a></li>
	<li><a href="deposite.jsp">Deposite</a></li>
    <li><a href="withdraw.jsp">Do Withdraw</a></li>
    <li><a href="get-balance.jsp">Get Balance</a></li>
	<li><a href="transfer.jsp">Trasnsfer Amount</a></li>
	<li><a href="view-reports.jsp">View Report</a></li>
	<li><a href="logOff.jsp">LogOut</a></li>
  </ul>
  <div class="menutitle">&nbsp;</div>
</div>

<p>&nbsp;</p>
<p>&nbsp;</p>
<p>&nbsp;</p>
<p>&nbsp;</p>	</td>
    <td width="482" colspan="2" style="padding:20px;">
	<div class="box1">
	<marquee>
	<h2><font color="#FF0000">IDS Banking System .</font></h2>
	</marquee>
	</div>
	<br/><p align="left" style="line-height:18px; padding:10px; font-weight:normal">
            The central concept of the application is to allow the  customer(s) to service virtually using the Internet with out going to bank and  allow customers to open new account, withdraw, deposit,
            close and  getting balance using this banking service.&nbsp;  The information pertaining to the customers stores on an RDBMS at the  server side (BANK).&nbsp; The Bank services  the customers
            according to the customer&rsquo;s intention and it updates and backups  of each customer transaction accordingly.</p>
	</td>
  </tr>
  <tr style="height:30px;">
    <td colspan="3" style="background-color:#2175bc;">&nbsp;</td>
  </tr>
</table>
</body>

</html>
<%

}
   
   }
   
   else
             {
       
       
    response.sendRedirect("blocked.jsp");   
       
   }
   %>