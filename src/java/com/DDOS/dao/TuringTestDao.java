/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.DDOS.dao;

import com.DDOS.jpcap.ddosattackdetection;
import com.DDOS.util.DBOperations;
import com.DDOS.util.DbConnection;
import java.awt.Toolkit;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;


public class TuringTestDao 
{
    Toolkit toolkit;
    Timer timer;
    
    public int getQuestionId(int prev)
    {
        int questionid=1;
        String query="SELECT queid FROM questionpooltbl";
        Connection con=DbConnection.con();
        try
        {
            Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet rs=st.executeQuery(query);
            rs.last();
            int size=rs.getRow();
            String sz=""+size;
            int gg=(int)getRandom("1", sz);
            while(gg==prev && prev!=0)
            {
                gg=(int)getRandom("1", sz);
            }
            rs.absolute(gg);
            questionid=rs.getInt(1);
        }
        catch(SQLException se)
        {
            System.out.println("getQuestionId  :"+se);
        }
        return questionid;
    }
    
    public boolean setQuestion(String question, String answer)
    {
        boolean flag=false;
        String query="INSERT INTO `questionpooltbl`(`queid`,`Question`,`answer`) VALUES ( SELECT MAX(queid) FROM questionpooltbl ,'"+question+"','"+answer+"');";
        flag=DBOperations.insertOrUpdateData(query, "setQuestion  ");
        return flag;
    }
    
    public ArrayList getQuestionSetByid(int queid)
    {
        ArrayList alist=new ArrayList();
        String query="SELECT * FROM questionpooltbl where queid="+queid;
        Connection con=DbConnection.con();
        try 
        {
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            if(rs.next())
            {
                alist.add(rs.getInt(1));
                alist.add(rs.getString(2));
                alist.add(rs.getString(3)); 
            }
        }
        catch(SQLException se)
        {
            System.out.println("getQuestionId  :"+se);
        }
        return alist;
    }
    
    public ArrayList getQuestionSet(int prev)
    {
        ArrayList alist=new ArrayList();
        String query="SELECT * FROM questionpooltbl";
        Connection con=DbConnection.con();
        try 
        {
            Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet rs=st.executeQuery(query);
            rs.last();
            int size=rs.getRow();
            String sz=""+size;
            int gg=(int)getRandom("1", sz);
            while(gg==prev && prev!=0)
            {
                gg=(int)getRandom("1", sz);
            }
            rs.absolute(gg);
            alist.add(rs.getInt(1));
            alist.add(rs.getString(2));
            alist.add(rs.getString(3)) ;   
        }
        catch(SQLException se)
        {
            System.out.println("getQuestionId  :"+se);
        }
        return alist;
    }
    
    
    public long getRandom(String min, String max)
    {
        double lkey;
        //String s="";
      
        double n1=Double.parseDouble(min);
        double n2=Double.parseDouble(max);
        
        double Random=n1+(Math.random()*(n2-n1));
        long key=Math.round(Random);
        
      
        return key;
    }
    
    
    public boolean isAnswerCorrect(int queid,String answer)
    {
        boolean flag=false;
        String query="SELECT answer FROM questionpooltbl WHERE queid="+queid+"and answer='"+answer+"'";
        flag=DBOperations.checkAvailabilityInDB(query, query);
        return flag;
    }
    
    
     public void AttackDetectionModule() 
    {
	toolkit = Toolkit.getDefaultToolkit();
        timer = new Timer();
        timer.schedule(new TuringTestDao.RemindTask(),
	               0,        //initial delay
	               1*1000);  //subsequent rate
    }
    
     public class RemindTask extends TimerTask 
     {

        public void run() 
        {
	   toolkit.beep();
                    
        }
     }
    
    
    public static void main(String[] args) 
    {
        TuringTestDao ttdao=new TuringTestDao();
        System.out.println("asas  :"+ttdao.getQuestionId(2));
    }
    
}
