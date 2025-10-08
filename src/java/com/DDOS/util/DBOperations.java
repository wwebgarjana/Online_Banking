/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.DDOS.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author PDG001
 */
public class DBOperations 
{
     public static boolean insertOrUpdateData(String query,String err)
    {
        boolean flag=false;
        Connection con=DbConnection.con();
        try
        {
            Statement st=con.createStatement();
            int i=st.executeUpdate(query);
            if(i>0)
            {
                flag=true;
            }
            st.close();
            con.close();
        }
        catch(SQLException se)
        {
            System.out.println("insertdata  :"+err+" -> "+se);
        }
     
        return flag;
    }
    
    public static ResultSet getDataFromTableDB(String query, String err)
    {
        ResultSet rs=null;
        Connection con=DbConnection.con();
        try
        {
            Statement st=con.createStatement();
            rs=st.executeQuery(query);   
            //st.close();
            //con.close();
        }
        catch(SQLException se)
        {
            System.out.println("getDataFromTableDB :"+err+" -> "+se);
        }  
       
        return rs;
    }
    
    
    public static boolean checkAvailabilityInDB(String query,String err)
    {
        boolean flag=false;
        Connection con=DbConnection.con();
        try
        {
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            flag=rs.next();
            rs.close();
            con.close();
        }
        catch(SQLException se)
        {
            System.out.println("checkAvailabilityInDB  :"+err+" -> "+se);
        }
       
        return flag;
    }
    
}
