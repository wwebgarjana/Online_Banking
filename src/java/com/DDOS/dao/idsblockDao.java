/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.DDOS.dao;

import com.DDOS.util.DataBaseConnection;
import java.sql.*;
import java.text.SimpleDateFormat;
/**
 *
 * @author sandip
 */
public class idsblockDao 
{
    public String getNextDate(int noofdays)
    {
         
        java.util.Date d=new java.util.Date();
        int MILLIS_IN_DAY = 1000 * 60 * 60 * 24;
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
        String nextdate=sdf.format(d.getTime()+(noofdays * MILLIS_IN_DAY));
        
        return nextdate;
    }
    
    public boolean unblockAccountNo(String accno)
    {
        boolean flag=false;
        DataBaseConnection dbc=new DataBaseConnection();
        Connection con=dbc.getConnection();
        String query="update createaccount set faildate=? ,failcount=0 where Account_No=?";
        try
        {
            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1, getNextDate(-1));
            ps.setString(2, accno);
            int i=ps.executeUpdate();
            if(i>0)
            {
                flag=true;
            }
        }
        catch(SQLException se)
        {
            System.out.println("unblockAccountNo :"+se);
        }
        
        return flag;
    }
    
    public static void insertLogs(String ip,String log)
    {
        DataBaseConnection dbc=new DataBaseConnection();
        Connection con=dbc.getConnection();
        String query="insert into logtbl (ipaddress,logdate,logs) values('"+ip+"',now(),'"+log+"')";
        try
        {
            Statement st=con.createStatement();
            int i=st.executeUpdate(query);
            st.close();
            con.close();
        }
        catch(SQLException se)
        {
            System.out.println("insertLogs : "+se);
        }
    }
    
    public static void truncateattacktbl()
    {
        DataBaseConnection dbc=new DataBaseConnection();
        Connection con=dbc.getConnection();
        String query="truncate attacktbl";
        try
        {
            Statement st=con.createStatement();
            int i=st.executeUpdate(query);
            st.close();
            con.close();
        }
        catch(SQLException se)
        {
            System.out.println("insertLogs : "+se);
        }
    }
    
    public static void insertAttackPer(String attack,double per)
    {
        if(isAttackAlreadyExists(attack))
        {
            UpdateAttackPer(attack, per);
        }
        else
        {
            insertNewAttackPer(attack, per);
        }
    }
    
    public static void insertNewAttackPer(String attack,double per)
    {
        DataBaseConnection dbc=new DataBaseConnection();
        Connection con=dbc.getConnection();
        String query="insert into attacktbl (attack,per) values('"+attack+"',"+per+")";
        try
        {
            Statement st=con.createStatement();
            int i=st.executeUpdate(query);
            st.close();
            con.close();
        }
        catch(SQLException se)
        {
            System.out.println("insertLogs : "+se);
        }
    }
    public static void UpdateAttackPer(String attack,double per)
    {
        DataBaseConnection dbc=new DataBaseConnection();
        Connection con=dbc.getConnection();
        String query="UPDATE `attacktbl` SET `per`="+per+" WHERE `attack`='"+attack+"'";
        
        try
        {
            Statement st=con.createStatement();
            int i=st.executeUpdate(query);
            st.close();
            con.close();
        }
        catch(SQLException se)
        {
            System.out.println("insertLogs : "+se);
        }
    }
    public static boolean isAttackAlreadyExists(String attack)
    {
        boolean flag=false;
        DataBaseConnection dbc=new DataBaseConnection();
        Connection con=dbc.getConnection();
        String query="select * from attacktbl where attack=?";
        try
        {
            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1, attack);
            ResultSet rs=ps.executeQuery();
                    
            flag=rs.next();
        }
        catch(SQLException se)
        {
            System.out.println("isAttackAlreadyExists :"+se);
        }
        return flag;
    }
    
    public static void insertBlockedIp(String ip)
    {
        DataBaseConnection dbc=new DataBaseConnection();
        Connection con=dbc.getConnection();
        String query="insert into blockediptbl (ipaddress) values('"+ip+"')";
        try
        {
            Statement st=con.createStatement();
            int i=st.executeUpdate(query);
            st.close();
            con.close();
        }
        catch(SQLException se)
        {
            System.out.println("insertBlockedIp : "+se); 
        }
    }
    
    public static boolean isIpBlocked(String ipaddress)
    {
        DataBaseConnection dbc=new DataBaseConnection();
        boolean flag=false;
        Connection con=dbc.getConnection();
        String query="select * from blockediptbl where ipaddress='"+ipaddress+"'";
        try
        {
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            if(rs.next())
            {
                flag=true;
            }
            st.close();
            con.close();
            
        }
        catch(SQLException se)
        {
            System.out.println("isIpBlocked : "+se);
        }

        return flag;
    }
    
    public static boolean unblockIp(String ipaddress)
    {
        DataBaseConnection dbc=new DataBaseConnection();
        boolean flag=false;
        Connection con=dbc.getConnection();
        String query="delete from blockediptbl where ipaddress='"+ipaddress+"'";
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
            System.out.println("unblockIp : "+se);
        }
        
        return flag;
    }
    
}
