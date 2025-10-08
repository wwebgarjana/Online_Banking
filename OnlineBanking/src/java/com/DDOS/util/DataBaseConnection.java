/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.DDOS.util;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Lenovo
 */
public class DataBaseConnection {
    
      Connection con=null;
    public Connection getConnection()
            
    {
        try
        {
            Class.forName("com.mysql.jdbc.Driver");
          
            con=DriverManager.getConnection("jdbc:mysql://localhost/bank_db","root","root");
        }catch(Exception e)
        {
            System.out.println(e);
        }
        return con;
    }
    
}
