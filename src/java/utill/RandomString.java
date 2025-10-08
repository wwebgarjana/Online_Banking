/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package utill;

import java.util.Random;

/**
 *
 * 
 */
public class RandomString
{
     public static void main(String args[]) 
     {
    String chars = "1234";
    Random r = new Random();
    int limit = 5;
    StringBuffer buf = new StringBuffer();

    
    for (int i = 0; i < limit ; i++) {
      buf.append(chars.charAt(r.nextInt(chars.length())));
    }
    System.out.println(buf);

  }
    
     //getting random string from emailid and server key
    public static String getRandomString( String chars)
    {
 
    Random r = new Random();
    int limit = 9;
    StringBuffer buf = new StringBuffer();

 
    for (int i = 0; i < limit ; i++) {
      buf.append(chars.charAt(r.nextInt(chars.length())));
    }
    
    
     return  buf.toString();
    }
}
