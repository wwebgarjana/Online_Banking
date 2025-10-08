/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.DDOS.dao;

import com.DDOS.util.DBOperations;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author PDG001
 */
public class DdosDetectDao 
{
    public ArrayList getsuspectedIPAddress(int num_period, int th)
    {
        ArrayList alist=new ArrayList();
        String query="SELECT * FROM  packetcounttbl WHERE COUNT > "+num_period+" and reqcount > "+th;
        try
        {
            ResultSet rs=DBOperations.getDataFromTableDB(query, "getsuspectedIPAddress");
            while(rs.next())
            {
                alist.add(rs.getString(1));
            }
        }
        catch(SQLException se)
        {
            System.out.println("getsuspectedIPAddresses  :"+se);
        }
        return alist;
    }
    
    
    public ArrayList getsuspectedIPAddressWithMax_Threshold( int max_th)
    {
        ArrayList alist=new ArrayList();
        String query="SELECT * FROM  packetcounttbl WHERE  reqcount> "+max_th;
        try
        {
            ResultSet rs=DBOperations.getDataFromTableDB(query, "getsuspectedIPAddressWithMax_Threshold");
            while(rs.next())
            {
                alist.add(rs.getString(1));
            }
        }
        catch(SQLException se)
        {
            System.out.println("getsuspectedIPAddressWithMax_Threshold  :"+se);
        }
        return alist;
    }
    
    
    
    public boolean setnum_periodThreshold(int numperiod)
    {
        boolean  flag=false;
        String query="UPDATE `utiltbl` SET `num_period`="+numperiod;
        flag=DBOperations.insertOrUpdateData(query, "setnum_periodThreshold ");
        return flag;
    }
    
    
    public int getnum_periodThreshold()
    {
        int threshold=0;
        String query="select num_period from utiltbl";
        try
        {
            ResultSet rs=DBOperations.getDataFromTableDB(query, "getnum_periodThreshold ");
            if(rs.next())
            {
                threshold=rs.getInt(1);
            }
        }
        catch(SQLException se)
        {
            System.out.println("getnum_periodThreshold  :"+se);
        }
        return threshold;
    }
    
    
    public boolean setThThreshold(int th)
    {
        boolean  flag=false;
        String query="UPDATE `utiltbl` SET `th`="+th;
        //System.out.println("setThThreshold query:"+query);
        flag=DBOperations.insertOrUpdateData(query, "getThThreshold ");
        return flag;
    }
    
    public int getThThreshold()
    {
        int threshold=0;
        String query="select th from utiltbl";
        try
        {
            ResultSet rs=DBOperations.getDataFromTableDB(query, "getThThreshold ");
            if(rs.next())
            {
                threshold=rs.getInt(1);
            }
        }
        catch(SQLException se)
        {
            System.out.println("getThThreshold  :"+se);
        }
        return threshold;
    }
    
    
    
    
    
     public boolean setMax_ThThreshold(int maxth)
    {
        boolean  flag=false;
        String query="UPDATE `utiltbl` SET `maxth`="+maxth;
        flag=DBOperations.insertOrUpdateData(query, "setMax_ThThreshold ");
        return flag;
    }
    
    
    public int getMax_ThThreshold()
    {
        int threshold=0;
        String query="select maxth from utiltbl";
        try
        {
            ResultSet rs=DBOperations.getDataFromTableDB(query, "getMax_ThThreshold ");
            if(rs.next())
            {
                threshold=rs.getInt(1);
            }
        }
        catch(SQLException se)
        {
            System.out.println("getMax_ThThreshold  :"+se);
        }
        return threshold;
    }
    
    
     public boolean setNode_ThThreshold(int nodeth)
    {
        boolean  flag=false;
        String query="UPDATE `utiltbl` SET `nodeth`="+nodeth;
        flag=DBOperations.insertOrUpdateData(query, "setNode_ThThreshold ");
        return flag;
    }
    
    
    public int getNode_ThThreshold()
    {
        int threshold=0;
        String query="select nodeth from utiltbl";
        try
        {
            ResultSet rs=DBOperations.getDataFromTableDB(query, "getNode_ThThreshold ");
            if(rs.next())
            {
                threshold=rs.getInt(1);
            }
        }
        catch(SQLException se)
        {
            System.out.println("getNode_ThThreshold  :"+se);
        }
        return threshold;
    }
     
     
    public int getTotalNoOfIPConnections()
    {
        int threshold=0;
        String query="SELECT COUNT(sourceip) FROM packetcounttbl";
        try
        {
            ResultSet rs=DBOperations.getDataFromTableDB(query, "getTotalNoOfIPConnections ");
            if(rs.next())
            {
                threshold=rs.getInt(1);
            }
        }
        catch(SQLException se)
        {
            System.out.println("getTotalNoOfIPConnections  :"+se);
        }
        return threshold;
    }
     
     public int getIPStatus()
     {
         int status=0;
         int node_th=getNode_ThThreshold();
         int th=getnum_periodThreshold();
           int noofconnections=getTotalNoOfIPConnections();
           if(node_th<noofconnections)
           {
               status=4;
           }
           else
           {
               updateIPStatusAfterCriticalCase();
               status=0;
           }
         return status;
     }
     
     public boolean updateIPStatusAfterCriticalCase()
     {
         boolean flag=false;
         String query="UPDATE ipaddresslisttbl SET statuslist=0 WHERE statuslist=4";
         flag=DBOperations.insertOrUpdateData(query, "updateIPStatusAfterCriticalCase ");
         return flag;
     }
     
     
     public ArrayList getIPAddressListWithStatus( int status)
    {
        ArrayList alist=new ArrayList();
        String query="SELECT * FROM `ipaddresslisttbl` WHERE statuslist = "+status;
        try
        {
            ResultSet rs=DBOperations.getDataFromTableDB(query, "getIPAddressListWithStatus");
            while(rs.next())
            {
                alist.add(rs.getString(1));
            }
        }
        catch(SQLException se)
        {
            System.out.println("getIPAddressListWithStatus  :"+se);
        }
        return alist;
    }
      
}
