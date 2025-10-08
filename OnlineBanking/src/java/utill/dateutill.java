package utill;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;


/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author deepak
 */
public class dateutill {
    
    public static String convertToMysqlDateTime(Date d)
    {
    
    java.util.Date dt = new java.util.Date();

java.text.SimpleDateFormat sdf = 
     new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

String currentTime = sdf.format(dt);
return currentTime;
    }
    
    public static String convertToMysqlDate(Date d)
    {
    
    java.util.Date dt = new java.util.Date();

java.text.SimpleDateFormat sdf = 
     new java.text.SimpleDateFormat("yyyy-MM-dd");

String currentTime = sdf.format(dt);
return currentTime;
    }
    
   public static String calculateDateTimeDiffInSecs(String startTime,String currentTime) throws Exception
   {
       String datediff="";
        String query="SELECT TIMESTAMPDIFF(SECOND, ?, ?)";
        Class.forName("com.mysql.jdbc.Driver");
        //movedb
        Connection con=DriverManager.getConnection(MOVEDB.dbURL,MOVEDB.dbUserName,MOVEDB.dbPassword);
        PreparedStatement ps=con.prepareStatement(query);
        ps.setString(1, startTime);
        ps.setString(2, currentTime);
        ResultSet rs=ps.executeQuery();
        if(rs.next())
        datediff=rs.getString(1);
        
        
        try
        {
            if(rs!=null)
                rs.close();
            
            if(con!=null)
                con.close();
            
           
       } catch (Exception e)
       {
           System.out.println(""+e);
       }
        
        return datediff;
   }
    
 
    
    public static void main(String[] args) throws Exception {
       
        System.out.println(" "+convertToMysqlDate(new Date()));;
        
    }
    
}
