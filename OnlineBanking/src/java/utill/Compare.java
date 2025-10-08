/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package utill;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.PixelGrabber;
import java.io.File;
 
public class Compare
{
    private String file1,file2;
       
 
public  static boolean processImage(String file1,String  file2)
{
 
Image image1 = Toolkit.getDefaultToolkit().getImage(file1);
Image image2 = Toolkit.getDefaultToolkit().getImage(file2);
 int[] data1 = null;
 int[] data2 = null;
try
{
 
PixelGrabber grab1 =new PixelGrabber(image1, 0, 0, -1, -1, false);
PixelGrabber grab2 =new PixelGrabber(image2, 0, 0, -1, -1, false);
 



if (grab1.grabPixels()) 
{
int width = grab1.getWidth();
int height = grab1.getHeight();
data1 = new int[width * height];
data1 = (int[]) grab1.getPixels();
}
 

 
if (grab2.grabPixels())
{
int width = grab2.getWidth();
int height = grab2.getHeight();
data2 = new int[width * height];
data2 = (int[]) grab2.getPixels();
}
 

 
}
catch (InterruptedException e1)
{
e1.printStackTrace();
return false;
}
return java.util.Arrays.equals(data1, data2);

}
 
public static void main(String args[]) 
{
    
   // System.out.println(processImage("c:\\images\\1.png", "c:\\images\\2.png"));
   
  
}


}