/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.DDOS.util;

import java.sql.*;
import utill.IDS;

/**
 *
 * @author sandip
 */
public class DbConnection 
{
 // public static Connection con;
   
  //static 
   public static Connection con()
  {
     Connection conn=null;
      try 
      {
          Class.forName("com.mysql.jdbc.Driver");
          //ids
           conn=DriverManager.getConnection(IDS.dbURL,IDS.dbUserName,IDS.dbPassword);
      } catch (Exception e)
      {
          System.out.println("Error "+e);
          e.printStackTrace();
      }
      return conn;
  }
   
    public static void main(String[] args) {
       DbConnection db=new DbConnection();
       db.con();
    }
}
