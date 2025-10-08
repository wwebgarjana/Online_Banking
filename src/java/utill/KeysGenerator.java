/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package utill;

import java.math.BigInteger;

/**
 *
 * @author Infort
 */

//for generating a server key
public class KeysGenerator {

   
    private static final String ALPHA_NUM="ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
   
    
    
   
    
    //function for generating server key
     public static String getServerKey()
     {
        int count = 8;

        StringBuilder builder = new StringBuilder();
        while (count-- != 0)
        {
            int character = (int) (Math.random() * ALPHA_NUM.length());
            builder.append(ALPHA_NUM.charAt(character));
        }
        return builder.toString();

    }
     
    public static void main(String[] args) 
    {
       
    }
}
