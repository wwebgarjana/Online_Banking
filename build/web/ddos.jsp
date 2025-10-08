<%@page import="com.onlinebank.bo.requestcountbo"%>
<%@page import="java.io.IOException"%><%@page import="java.net.MalformedURLException"%><%@page import="java.net.HttpURLConnection"%>
<%@page import="java.net.URL"%>

<%!

String str=":8084/OnlineBanking";;
  
  
  
public static boolean pingUrl(final String address) {
 try {
  final URL url = new URL("http://" + address);
  final HttpURLConnection urlConn = (HttpURLConnection) url.openConnection();
  urlConn.setConnectTimeout(1000 * 10); // mTimeout is in seconds
  final long startTime = System.currentTimeMillis();
  urlConn.connect();
  final long endTime = System.currentTimeMillis();
  if (urlConn.getResponseCode() == HttpURLConnection.HTTP_OK) {
   System.out.println("Time (ms) : " + (endTime - startTime));
   System.out.println("Ping to "+address +" was success");
   return true;
  }
 } catch (final MalformedURLException e1) {
  e1.printStackTrace();
 } catch (final IOException e) {
  e.printStackTrace();
 }
 return false;
}


%>
<%
  
   System.out.print("IP...........  "+request.getRemoteAddr()+"   "  );
   
 str=request.getLocalAddr()+":"+request.getLocalPort()+"/OnlineBanking";
   request.getSession().setAttribute("cip",request.getRemoteAddr());
   
   String ip=request.getRemoteAddr();
   
   for(int i=0;i<100;i++)
             {
       
 
                   
                      
                                       pingUrl(str+"?ip="+ip);
          
   }
   
   response.sendRedirect("jsp/TuringTest.jsp");
 %>
