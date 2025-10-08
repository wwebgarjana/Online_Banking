<%@page import="java.util.Date"%><%
      long ctime=0;
      long stime=0;
      long stimesec=0;
      long ctimesec=0;
      long timediff=0;
      long totaltime=20;
      String timeup="";        
       Date d=new Date();
if (session.getAttribute("starttime") != null && session.getAttribute("starttime") != "") 
{
  
   String stimestr=session.getAttribute("starttime").toString();
   stime=Long.parseLong(stimestr);
   stimesec=stime/1000;
   
   ctime=d.getTime();
   ctimesec=ctime/1000;
   timediff=stimesec-ctimesec;
   if((totaltime+timediff)>=0)
   {
       //session.setAttribute("starttime", d.getTime());
       
     
   
   //out.println("stime :"+stimesec+ " ctime :"+ctimesec+ " timediff :"+(totaltime+timediff));
  // if()
   %>Time Remaining: <%=(totaltime+timediff)%><%=timeup%><%
        
        }
     else
     {
       timeup="TimeUp";
       
       
       %><%=timeup%><%
      // out.println(timeup);
     }
       
   
}
else
{
    session.setAttribute("starttime", d.getTime());
}

%>
