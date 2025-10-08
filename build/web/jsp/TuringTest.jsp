


<%@page import="java.util.ArrayList"%>
<%@page import="com.DDOS.dao.TuringTestDao"%>
<%@ taglib uri="http://www.servletsuite.com/servlets/ajaxtimertag" prefix="a" %> 
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link type="text/css" href="../css/style.css" rel="stylesheet" />
        <script language="JavaScript" src="../js/cjajax.js"></script> 
        <title>Turing Test</title>
       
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
        
        <script type="text/javascript" >
           
            
            function ss() 
            {
                //Session["starttime"] =txt;
                alert('sasa');
                var sss=document.getElementById("timere").value;
                alert(sss);
            }
            
            
        </script> 
    </head>
    <body class="banner">
         <a:AjaxTimer id="i1" url="newContent.jsp" timeout="1" handler="myHandler"></a:AjaxTimer>
        <div id="mainpage">
            <div id="tablemargin">
               <h1> <div id="timer"></div></h1>
                <input type="hidden" name="timere" id="timere" />
                
        <%

            TuringTestDao ttdao=new TuringTestDao();
            ArrayList alist=new ArrayList();
            String queidstr="1";
            int queid=1;
            queidstr=request.getParameter("qid");
            if(queidstr!=null)
            queid=Integer.parseInt(queidstr);
            alist=ttdao.getQuestionSetByid(queid);
            session.setAttribute("queid", alist.get(0));  
            session.setAttribute("answer", alist.get(2)); 
            out.println(alist.get(0));
            out.println(alist.get(2));
if (request.getSession().getAttribute("failcounter") != null && request.getSession().getAttribute("failcounter") != "") 
                {
                    out.print("Fail Count :"+request.getSession().getAttribute("failcounter").toString());
                }
          
if (request.getSession().getAttribute("pastURL") != null && request.getSession().getAttribute("pastURL") != "") 
    {
       // out.print("Past Url :"+request.getSession().getAttribute("pastURL").toString());
    }             
            
            
            int queno=0;
             if (request.getSession().getAttribute("Question") != null && request.getSession().getAttribute("Question") != "") 
            {
                queno=Integer.parseInt(request.getSession().getAttribute("Question").toString());
               // queno++;
               // request.getSession().setAttribute("Question", queno);
            }
            else
            {
                request.getSession().setAttribute("Question", 1);
            }
            
        %>
        <h1>Question : <%=queno%></h1>
        <form name="form1" id="form1" action="../TestController" method="post"> 

                <table border="1" cellpadding="10">
                    <tr >
                          <td style="font-size: 25px; width: 1000px; " ><%=alist.get(1)%></td>
                    </tr>
                    <tr>
                        <td colspan="2"><input type="text" name="curranswer" style="width: 200px; height: 25px; font-size: 20px;"/></td>
                    </tr>
                    <tr>
                        <td><input type="submit" name="btnsubmit" value="Submit">
                        <input type="reset" name="Reset" value="Reset">
<!--                        <input type="button" name="resetcounter" value="Reset Counter" onkeypress="updateSession();">
                        
                        <input type="button" name="resetcounterss" onclick="ss('<%=new java.util.Date().getTime()/1000%>');">-->
                        </td>
                    </tr>
                    
                        
                    
                </table>
            </form>    
            </div>
        </div>
        
    </body>
</html>
