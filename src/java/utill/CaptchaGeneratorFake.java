/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package utill;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;

/**
 *
 * 
 */
public class CaptchaGeneratorFake 
{
    
    public static BufferedImage getCaptcha() throws IOException
    {
    
    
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
    String captchaString = (Long.toString(Math.abs(randomChars.nextLong()), 18)).substring(0, numberOfChars);

    //buffered image for captcha
    BufferedImage biImage = new BufferedImage(captchaWidth, captchaHeight, BufferedImage.TYPE_INT_RGB);
    Graphics2D g2dImage = (Graphics2D) biImage.getGraphics();

    
    //seting font,color & filling rectangle for captcha
    g2dImage.setColor(new Color(255,255,255));
    g2dImage.fillRect(0, 0, captchaWidth, captchaHeight);
    g2dImage.setFont(arialFont);
    
    //writing chars on filled rectangle
    for (int i = 0; i < numberOfChars; i++)
    {
        g2dImage.setColor(new Color(0,0,0));
        if (i % 2 == 0)
        {
            g2dImage.drawString(captchaString.substring(i, i + 1), 25 * i, 24);
        } 
        else 
        {
            g2dImage.drawString(captchaString.substring(i, i + 1), 25 * i, 35);
        }
    }

    //dispose graphics object
    g2dImage.dispose();
    
    return biImage;
    
    }
    
    public static void main(String[] args) throws IOException {
     
        FileOutputStream fos=new FileOutputStream("d:\\2.png");
        ImageIO.write(getCaptcha(), "png",fos);
    }
    
}
