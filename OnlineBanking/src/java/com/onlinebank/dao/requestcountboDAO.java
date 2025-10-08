/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.onlinebank.dao;

import com.onlinebank.bo.requestcountbo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import utill.MOVEDB;

/**
 *
 * @author PDG002
 */
public class requestcountboDAO
{
    public static Connection prepareConn() {
		Connection c=null;
		try {
	    	Class.forName("com.mysql.jdbc.Driver");
                //movedb
	    	c = DriverManager.getConnection(MOVEDB.dbURL,MOVEDB.dbUserName,MOVEDB.dbPassword);
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		return c;
	}//prepareConn
	
	public static void closeConn(Connection c){
		try {
			if(c!=null)
				c.close();    
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
	}//closeConn
    
        
    public static int addReqCount(String sql)
    {
        
        int update = 0;
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			update = st.executeUpdate(sql);    
		}
		catch (Exception ex) {
			System.out.println (ex);
                        System.out.println(sql);
		}
		closeConn(c);
		return update;
	}
    
    
      public static int updateReqCount(String sql)
    {
        
        int update = 0;
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			update = st.executeUpdate(sql);    
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return update;
	}
      
       public static int deleteIP(String sql)
    {
        
        int update = 0;
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			update = st.executeUpdate(sql);    
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return update;
	}
      
        public static int[] getReqTHs(String sql)
    {
        
        int count[] = new int[2];
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(sql); 
                        
                        if(rs.next())
                        {
                           int a= rs.getInt(1);
                        int b= rs.getInt(2);
                        
                        count[0]=a;
                        count[1]=b;
		}}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return count;
	}
      
        
        
         
        public static String[] getReqCntStartTime(String sql)
    {
        
        String count[] = new String[2];
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(sql); 
                        
                        if(rs.next())
                        {
                           String a= rs.getString(2);
                        String b= rs.getString(3);
                        
                        count[0]=a;
                        count[1]=b;
		}}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return count;
	}
      
      
       public static boolean checkBlockedIP(String sql) {
		boolean check = false;
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(sql);
			if(rs.next() == true){
				check = true;
			}else {
				check = false;
			}
		}
		catch (Exception ex) {
                    
			System.out.println (ex);
		}
		closeConn(c);
		return check;
	}
       
       
           public static int blockIP(String sql)
              {
        
        int update = 0;
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			update = st.executeUpdate(sql);    
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return update;
	}
           
           
           
    
       
       
        
    }
    

