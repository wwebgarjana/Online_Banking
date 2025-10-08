package com.onlinebank;

import com.DDOS.bo.blockedIPBo;
import java.sql.*;
import java.util.*;
import utill.MOVEDB;

public class BankCommons {

    public static int updateFailCount(String sql) {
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
    
    
    public static ArrayList<logBO> getLogs(String query)
    {
    ArrayList<logBO> loglist = new ArrayList<logBO>();
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(query);
			while(rs.next())
                        {
                            logBO b=new logBO();
                            b.setId(rs.getString(1));
                            b.setIpaddress(rs.getString(2));
                            b.setLogdate(rs.getString(3));
                            b.setLOGS(rs.getString(4));
                            loglist.add(b); 
			}
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return loglist;
    
    
    }
    
    
    public static boolean checkBlockedUser(String sql) {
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
	
	public static int update(String sql) {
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
	
	public static boolean checkUser(String sql) {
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
	
	public static ArrayList getAccountNoByName(String sql) {
		ArrayList a = new ArrayList();
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while(rs.next()){
				a.add(rs.getInt(1)+"");
			}
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return a;
	}

	//------------
	
	public static String getNameByNo(String sql) {
		String name = "";
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while(rs.next()){
				name = rs.getString(1);
			}
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return name;
	}
	
	//--------------------------	
	public static ArrayList getAccountByName(String sql) {
		ArrayList a = new ArrayList();
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while(rs.next()){
				ArrayList o = new ArrayList();
				o.add(rs.getInt(1)+"");
				o.add(rs.getString(2));
				a.add(o);
			}
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return a;
	}
	
	public static ArrayList getAccountDetailsByName(String sql) {
		ArrayList a = new ArrayList();
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while(rs.next()){
				ArrayList o = new ArrayList();
				o.add(rs.getInt(1)+"");
				o.add(rs.getString(2));
				o.add(rs.getInt(3)+"");
				o.add(rs.getInt(4)+"");
				o.add(rs.getString(5));
				a.add(o);
			}
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return a;
	}
	
        public static ArrayList<userBO> getAccountDetailsByName1(String sql) {
		ArrayList<userBO> o = new ArrayList<userBO>();
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while(rs.next()){
				userBO b=new userBO();
				b.setUname(rs.getString(1));
				b.setUpass(rs.getString(2));
				b.setSec_question(rs.getString(3));
				b.setAnswer(rs.getString(4));
				b.setAddress(rs.getString(5));
                                b.setEmail(rs.getString(6));
                                b.setMobile(rs.getString(7)+"");
				o.add(b);
			}
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return o;
	}
        
        
        public static ArrayList<blockedIPBo> getBlockedIPDetails(String sql) {
		ArrayList<blockedIPBo> o = new ArrayList<blockedIPBo>();
		Connection c=null;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while(rs.next()){
				blockedIPBo b=new blockedIPBo();
				b.setIp(rs.getString(1));
				b.setDate(rs.getString(2));
				
				o.add(b);
			}
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return o;
	}
        
        
	public static int getBalance(String sql) {
		Connection c=null;
		int balance=0;
		try {
			c = prepareConn();
			Statement st = c.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while(rs.next()){
				balance = rs.getInt(1);
			}
		}
		catch (Exception ex) {
			System.out.println (ex);
		}
		closeConn(c);
		return balance;
	}
	   public static void main(String[] args) {
          prepareConn();
    }
//	public static void main (String[] args) {
//		String sql="select ac.acc_no, max(tx.balance) from tx_details tx, acc_details ac where ac.uname = tx.uname  and tx.uname='tousif'";
//		ArrayList a = getBalanceByName(sql);
//		System.out.println (a);
//	}
}