package com.DDOS.Controller;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class CaptchaGenerator extends HttpServlet
{

    
 protected void processRequest(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException 
 {

  
  
  //getting server key
  String serverKey=utill.KeysGenerator.getServerKey();
     System.out.println("in captcha");
    //path for saving captcha
    String   path=request.getRealPath(request.getContextPath());
    String username=request.getSession().getAttribute("cust_name").toString();
  //old  path=path.substring(0,path.lastIndexOf("\\"))+"\\images\\"+username+"_Captcha.png";
    //new
    path="d:\\"+username+"_Captcha.png";
    //random string for captcha ( from server key and emialid)
    
    FileOutputStream captchaOS=new FileOutputStream(path);
    
    
    //number of characters for captcha 
    int numberOfChars = 8;

   //height & width for captcha
    int captchaHeight = 50;
    int captchaWidth = 200;

   
    //font for captcha
    Font arialFont = new Font("Arial", Font.BOLD, 30);
    

    //getting random characters for captcha
    Random randomChars = new Random();
    
    //preparing string for captcha
    String captchaString = serverKey;;//(Long.toString(Math.abs(randomChars.nextLong()), 36)).substring(0, numberOfChars);
     System.out.println("Key is  "+serverKey);
    //buffered image for captcha
    BufferedImage biImage = new BufferedImage(captchaWidth, captchaHeight, BufferedImage.TYPE_INT_RGB);
    Graphics2D g2dImage = (Graphics2D) biImage.getGraphics();

    
    //seting font,color & filling rectangle for captcha
    g2dImage.setColor(new Color(255,255,255));
    g2dImage.fillRect(0, 0, captchaWidth, captchaHeight);
    g2dImage.setFont(arialFont);
    request.getSession().setAttribute("captchastring",serverKey);
    //writing chars on filled rectangle
    for (int i = 0; i < numberOfChars; i++)
    {
        g2dImage.setColor(new Color(0,0,0));
        
        g2dImage.drawString(serverKey.charAt(i)+"", 25 * i, 24);
       
    }

  
    //writing captcha to file
    ImageIO.write(biImage, "jpeg", captchaOS);
  
    //dispose graphics object
    g2dImage.dispose();
    
     FileInputStream fis=null;
       
   fis=new FileInputStream(path);
byte [] b=new byte[fis.available()];
fis.read(b);
fis.close();
captchaOS.close();
response.getOutputStream().write(b);
    
    
}



protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

}