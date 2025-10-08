<%-- 
    Document   : captcha
    Created on : Mar 11, 2014, 12:59:28 PM
    Author     : PDG002
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.servletsuite.com/servlets/ajaxtimertag" prefix="a" %> 
<!DOCTYPE html>
<html>
    <head>
         <link type="text/css" href="css/style.css" rel="stylesheet" />
        <script language="JavaScript" src="js/cjajax.js"></script> 
          <script language="JavaScript"> 
            function myHandler(txt1, xmlDoc) 
            { var txt=txt1.trim();
                
                //alert(txt);
                if(txt!="TimeUp")
                {
                    
                    document.getElementById("timer").innerHTML=txt;
                    document.getElementById("timere").value=txt;
//                    document.getElementById("qqq").value=txt+"aa";
                }
                else
                {
                    
//                    document.getElementById("qqq").value=txt+"ss";
                 
                    document.form1.submit();
                       //alert(txt);
                    
                }
               // var ss="hjgf"+txt;
                //ss=ss+"nv m k";
                 //document.getElementById("qqq").value=ss;
            } 
    </script>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
       
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <a:AjaxTimer id="i1" url="newContent.jsp" timeout="20" handler="myHandler"></a:AjaxTimer>
        <h1><div id="timer"></div></h1>
          
          <form action="CaptchaCheck" method="post" name="form1">
              <input type="hidden" name="timere" id="timere" />
            Captcha:- <img src="CaptchaGenerator" height="200" width="300"/><br/>
            Enter Above Captcha:<input type="text" name="captcha"/>
         
            <input type="submit" value="submit" />
        </form>
        
    </body>
</html>
