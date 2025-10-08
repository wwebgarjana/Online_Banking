/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package utill;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.sql.*;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author infort010
 */
public class DbConnection
{
    public static final String dburl;
    public static final String dbName;
    public static final String username;
    public static final String password;
     public static final String driver;
    static
    {
       InputStream l=DbConnection.class.getResourceAsStream("dbProperties.properties");
        Properties p=new Properties();
        try {
            p.load(new InputStreamReader(l));
        } catch (IOException ex) {
            Logger.getLogger(DbConnection.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        dburl=p.getProperty("dburl");
        dbName=p.getProperty("dbName");
        username= p.getProperty("username");
        password=p.getProperty("password");
        driver=p.getProperty("driver");
    
    
    }
    
    
    public Connection con = null;

    public DbConnection() throws SQLException, ClassNotFoundException {

         System.out.println(dbName);
        System.out.println(driver);
        Class.forName(driver);

        con = DriverManager.getConnection(dburl,username,password);
    }

    public Connection connect() {
        return con;
    }

    public static void main(String[] args) throws IOException {
//        InputStream l=DbConnection.class.getResourceAsStream("dbProperties.properties");
//        Properties p=new Properties();
//        p.load(new InputStreamReader(l));
//        System.out.println(p.getProperty("dburl"));
       
       
    }

}
