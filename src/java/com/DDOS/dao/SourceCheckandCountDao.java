
package com.DDOS.dao;

import com.DDOS.util.DBOperations;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;

public class SourceCheckandCountDao 
{
    
    /*****************************************  ipaddresslisttbl  ***************************************/
    
    
    public boolean insertSourceIP(String ip, int status)
    {
        boolean flag=false;
        String query="INSERT INTO `ipaddresslisttbl`(`ipaddress`,`statuslist`) VALUES ( '"+ip+"','"+status+"')";
        flag=DBOperations.insertOrUpdateData(query, "insertsourceip");
        return flag;
    }
    
    public boolean updateSourceIPStatus(String ip, int status)
    {
        boolean flag=false;
        String query="UPDATE `ipaddresslisttbl` SET `statuslist`='"+status+"' WHERE `ipaddress`='"+ip+"'";
        //System.out.println("updateSourceIPStatus  query  :"+query);
        flag=DBOperations.insertOrUpdateData(query, "updateSourceIPStatus");
        return flag;
    }
    
    public boolean isSourceIPAlreadyExists(String ip)
    {
        boolean flag=false;
        String query="select * from ipaddresslisttbl where `ipaddress`='"+ip+"'";
        flag=DBOperations.checkAvailabilityInDB(query, "isSourceIPAlreadyExists");
        return flag;
    }
    
    public int getSourceIPStatus(String ip)
    {
        int status=0;
        String query="select statuslist from ipaddresslisttbl where `ipaddress`='"+ip+"'";
        try
        {
            ResultSet rs=DBOperations.getDataFromTableDB(query, "getSourceIPStatus");
            if(rs.next())
            {
                status=rs.getInt(1);
            }
        }
        catch(SQLException se)
        {
            System.out.println("getSourceIPStatus  :"+se);
        }   
        return status;
    }
   
    public boolean isIPValidForCountingmodule(String ip)
    {
        boolean flag=false;
        String query="SELECT * FROM ipaddresslisttbl WHERE ipaddress='"+ip+"' AND statuslist=0";
        flag=DBOperations.checkAvailabilityInDB(query, "isIPValidForCountingmodule");
        return flag;
    }
    
    
    
    
    /*****************************************  packetcounttbl  ***************************************/
    
    
    
    
     public boolean insertPacketCount(String sip,String dip)
    {
        boolean flag=false;
        String query="INSERT INTO `packetcounttbl`(`sourceip`,`destip`,`count`) VALUES ( '"+sip+"','"+dip+"','1')";
        flag=DBOperations.insertOrUpdateData(query, "insertPacketCount");
        return flag;
    }
    
     
    public boolean updatePacketCount(String sip, String dip)
    {
        boolean flag=false;
        String query="UPDATE `packetcounttbl` SET `count`=count+1 WHERE `sourceip`='"+sip+"' AND `destip`='"+dip+"'";
        flag=DBOperations.insertOrUpdateData(query, "updateSourceIPStatus");
        return flag;
    }
    
    
    public boolean isSourceDestinationPacketCountAlreadyExists(String sip, String dip)
    {
        boolean flag=false;
        String query="select * from packetcounttbl WHERE `sourceip`='"+sip+"' AND `destip`='"+dip+"'";
        flag=DBOperations.checkAvailabilityInDB(query, "isSourceDestinationPacketCountAlreadyExists");
        return flag;
    }
    
    
    public int getSourceIPPacketCount(String ip)
    {
        int status=0;
        String query="select count from ipaddresslisttbl where `ipaddress`='"+ip+"'";
        try
        {
            ResultSet rs=DBOperations.getDataFromTableDB(query, "getSourceIPPacketCount");
            if(rs.next())
            {
                status=rs.getInt(1);
            }
        }
        catch(SQLException se)
        {
            System.out.println("getSourceIPStatus  :"+se);
        }   
        return status;
    }
    
    
    
    public boolean ResetPacketCount()
    {
        boolean flag=false;
        String query="UPDATE `packetcounttbl` SET `count`=0";
        flag=DBOperations.insertOrUpdateData(query, "FlushPacketCount");
        return flag;
    }
    
    
    public boolean TruncatePacketCount()
    {
        boolean flag=false;
        String query="TRUNCATE TABLE `packetcounttbl`";
        flag=DBOperations.insertOrUpdateData(query, "FlushPacketCount");
        return flag;
    }
    
   public boolean insertRequestCount(String sip,String dip)
    {
        boolean flag=false;
        String query="INSERT INTO `packetcounttbl`(`sourceip`,`destip`,`reqcount`) VALUES ( '"+sip+"','"+dip+"','1')";
        flag=DBOperations.insertOrUpdateData(query, "insertRequestCount");
        return flag;
    }
    
     
    public boolean updateRequestCount(String sip, String dip)
    {
        boolean flag=false;
        String query="UPDATE `packetcounttbl` SET `reqcount`=reqcount+1 WHERE `sourceip`='"+sip+"' AND `destip`='"+dip+"'";
        flag=DBOperations.insertOrUpdateData(query, "updateRequestCount");
        return flag;
    }
    
    public boolean updateConnectionCount(String sip, String dip)
    {
        boolean flag=false;
        if(isSourceDestinationPacketCountAlreadyExists(sip, dip))
        {
            updateRequestCount(sip, dip);
        }
        else
        {
            insertRequestCount(sip, dip);
        }
        return flag;
    }
    
     /*****************************************  packetcounttbl  ***************************************/
   
}
