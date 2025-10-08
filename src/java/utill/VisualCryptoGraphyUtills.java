package utill;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.ColorConvertOp;
import java.io.File;
import java.security.SecureRandom;

import javax.imageio.ImageIO;


public class VisualCryptoGraphyUtills
{

    
    
        /*for creating key image by using original image*/
    //generateKey
	public static BufferedImage createKeyImage(int srcwidth, int srcheight)
        {
            
		
            
                //width of key image
                srcwidth *= 2;
                
                //height of key image
		srcheight *= 2;
		
                // generate empty key image
		BufferedImage keyImage = new BufferedImage(srcwidth, srcheight, BufferedImage.TYPE_INT_ARGB);
		
                //graphics object for writing 
                Graphics2D keyImageGraphics2D = keyImage.createGraphics();
		
	
                // fill it with a fully transparent "white" 
		keyImageGraphics2D.setColor(new Color(255, 255, 255, 0));
		keyImageGraphics2D.fillRect(0, 0, srcwidth, srcheight);
		
		
                // fill it with the random key structure
		keyImageGraphics2D.setColor(new Color(0, 0, 0, 255));
		
		
               
                //for random pixel generation 
		SecureRandom secureRandomNoGen = new SecureRandom();
		
		
		for (int y = 0; y < srcheight; y += 2)
                {
			for (int x = 0; x < srcwidth; x += 2) 
                        {
				// determine the two pixels
				int px1 = secureRandomNoGen.nextInt(4);
				int px2 = secureRandomNoGen.nextInt(4);
				while (px1 == px2) px2 = secureRandomNoGen.nextInt(4);
				
				// determine the coordinates of them
				int px1x = (px1 < 2) ? px1 : px1 - 2;
				int px1y = (px1 < 2) ? 0 : 1;
				int px2x = (px2 < 2) ? px2 : px2 - 2;
				int px2y = (px2 < 2) ? 0 : 1;
				
				// write them
				keyImageGraphics2D.fillRect(x + px1x, y + px1y, 1, 1);
				keyImageGraphics2D.fillRect(x + px2x, y + px2y, 1, 1);
			}
		}
                
		keyImageGraphics2D.dispose();
		return keyImage;
	}
	
	
        
        /*for checking key file*/
        
	public static BufferedImage CheckEncryptedImage(File keyFile) 
        {
		if (keyFile == null)
                {
                  return null;
                }
                  

                BufferedImage imgKey = null;
		try 
                {
			imgKey = ImageIO.read(keyFile);
		}
                catch (Exception ex)
                {
			return null;
		}
		
		// check if width + height are divisable by 2
		if (imgKey.getWidth() % 2 != 0)
                {
                    return null;
                }
                    
                
		if (imgKey.getHeight() % 2 != 0)
                {
                
                    return null;
                }
                    
		
		// convert image to ARGB
                if(imgKey.getType() != BufferedImage.TYPE_INT_ARGB) 
                {
			BufferedImage raw_image = imgKey;
			imgKey = new BufferedImage(raw_image.getWidth(), raw_image.getHeight(), BufferedImage.TYPE_INT_ARGB);
			new ColorConvertOp(null).filter(raw_image, imgKey);
		}
                
		
		// checking for black  or white pixels
		// also count those
		long lAmountOfTotalPixels = 0;
		long lAmountOfBlackPixels = 0;
		
		for(int i = 0; i < imgKey.getHeight(); i++)
                {
			for(int j = 0; j < imgKey.getWidth(); j++) 
                        {
				int iRgb = imgKey.getRGB(j, i);
				
				// white to transparent
				if(iRgb == Color.WHITE.getRGB()) 
                                {
					imgKey.setRGB(j, i, 0x00FFFFFF);
					iRgb = imgKey.getRGB(j, i);
				}
				
				// check if pixel is transparent or black
				if(iRgb>>>24 == 0) 
                                {
					++lAmountOfTotalPixels;
				}
                                else if (iRgb == Color.BLACK.getRGB()) 
                                {
					++lAmountOfTotalPixels;
					++lAmountOfBlackPixels;
				}
                                else
                                {
					return null;
				}
				
			}
		}
                
		if (lAmountOfTotalPixels / lAmountOfBlackPixels != 2)
                {
                
                    return null;
                }
		
		return imgKey;
	}
        
        
        	      
        
        /*loads captcha image.checks if image is valid or not ie it only contains white(trasperant) and black pixels
        if image is smaller then it is resized*/
        
	public static BufferedImage CheckSourceImage(File sourceFile, int width, int height, boolean resize) 
        {
		if (sourceFile == null)
                {
                    return null;
                
                }
                
		BufferedImage sourceImage = null;
		
                
                try 
                {
			sourceImage = ImageIO.read(sourceFile);
		}
                catch (Exception ex) 
                {
			return null;
		}
                
		
		if (resize && (sourceImage.getWidth() > width || sourceImage.getHeight() > height))
                {
                    
                    return null;
                
                }
		
		// convert source image to ARGB
		if (sourceImage.getType() != BufferedImage.TYPE_INT_ARGB) 
                {
			BufferedImage raw_image = sourceImage;
			sourceImage = new BufferedImage(raw_image.getWidth(), raw_image.getHeight(), BufferedImage.TYPE_INT_ARGB);
			new ColorConvertOp(null).filter(raw_image, sourceImage);
		}
                
		
		// checking for black and transparent or white pixels
		//colored pixels converted to black or transparent
		for(int i = 0; i < sourceImage.getHeight(); i++)
                {
			for(int j = 0; j < sourceImage.getWidth(); j++) 
                        {
				int iRgb = sourceImage.getRGB(j, i);
				
				// white to transparent
				if(iRgb == Color.WHITE.getRGB())
                                {
					sourceImage.setRGB(j, i, 0x00FFFFFF);
					iRgb = sourceImage.getRGB(j, i);
				}
				
				// check if pixel is either fully transparent or black
				if(!(iRgb>>>24 == 0 || iRgb == Color.BLACK.getRGB())) 
                                {
					int r = (iRgb & 0x00FF0000)>>16;
					int g = (iRgb & 0x0000FF00)>>8;
					int b = iRgb & 0x000000FF;
					
                                        // brightness  (Euclidean metric by Pythagorean formula)
					double brightness = (0.2126 * r) + (0.7152 * g) + (0.0722 * b);
                                        
					if (brightness > (255/2))
                                        {
						// transparent
                                            
						sourceImage.setRGB(j, i, 0x00FFFFFF);
					}
                                        else
                                        {
						// black
                                            
						sourceImage.setRGB(j, i, Color.BLACK.getRGB());
					}
				}
				
			}
		}
		
		// resize image
		if (!resize || (sourceImage.getWidth() == width && sourceImage.getHeight() == height)) 
                {
                    return sourceImage;
                }
                
                
		BufferedImage imgSrcRes =  new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
                
		Graphics2D g = imgSrcRes.createGraphics();
                
		int x = (width - sourceImage.getWidth()) / 2;
                
		int y = (height - sourceImage.getHeight()) / 2;
                
		g.drawImage(sourceImage, x, y, sourceImage.getWidth() + x, sourceImage.getHeight() + y, 0, 0, sourceImage.getWidth(), sourceImage.getHeight(), null);
                
		g.dispose();
		
		return imgSrcRes;
	}
        
        
	
	
        
        /*creating encrypted image by using captcha image(source image) and key image*/
	public static BufferedImage generateEncryptedImage(BufferedImage imgKey, BufferedImage imgSrc) 
        {
		if (imgKey == null || imgSrc == null)
                {
                    return null;
                }
                
		// check for key/source file match
		if (imgSrc.getWidth() != imgKey.getWidth() / 2 || imgSrc.getHeight() != imgKey.getHeight() / 2)
                {
                    return null;
                }
		
		// resize the source to the size of the key
		BufferedImage imgSrcRes =  new BufferedImage(imgKey.getWidth(), imgKey.getHeight(), BufferedImage.TYPE_INT_ARGB);
                
		Graphics2D g = imgSrcRes.createGraphics();
                
		g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
                
		g.drawImage(imgSrc, 0, 0, imgKey.getWidth(), imgKey.getHeight(), 0, 0, imgSrc.getWidth(), imgSrc.getHeight(), null);
                
		g.dispose();
		
		BufferedImage imgEncr =  new BufferedImage(imgKey.getWidth(), imgKey.getHeight(), BufferedImage.TYPE_INT_ARGB);
                
		Graphics2D encrGraphics = imgEncr.createGraphics();
		
		// fill  with  "white" 
		encrGraphics.setColor(new Color(255, 255, 255, 0));
		encrGraphics.fillRect(0, 0, imgEncr.getWidth(), imgEncr.getHeight());
		
		// encrypt
		encrGraphics.setColor(new Color(0, 0, 0, 255));
		
		// each 2x2-pixel-pack has 2 pixels to set
		for (int y = 0; y < imgEncr.getHeight(); y += 2)
                {
			for (int x = 0; x < imgEncr.getWidth(); x += 2) 
                        {
				// because 1 black pixel of the original image is now a square of 4 black pixels,
				// only the first pixel has to be checked
				if (imgSrcRes.getRGB(x, y) == Color.BLACK.getRGB())
                                {
					// write the two pixels to complete the block together with the key
					if (imgKey.getRGB(x, y)>>>24 == 0) encrGraphics.fillRect(x, y, 1, 1);
					if (imgKey.getRGB(x + 1, y)>>>24 == 0) encrGraphics.fillRect(x + 1, y, 1, 1);
					if (imgKey.getRGB(x, y + 1)>>>24 == 0) encrGraphics.fillRect(x, y + 1, 1, 1);
					if (imgKey.getRGB(x + 1, y + 1)>>>24 == 0) encrGraphics.fillRect(x + 1, y + 1, 1, 1);
				}
                                else
                                {
					// write the two pixels at the same position in the key
					if (imgKey.getRGB(x, y) == Color.BLACK.getRGB()) encrGraphics.fillRect(x, y, 1, 1);
					if (imgKey.getRGB(x + 1, y) == Color.BLACK.getRGB()) encrGraphics.fillRect(x + 1, y, 1, 1);
					if (imgKey.getRGB(x, y + 1) == Color.BLACK.getRGB()) encrGraphics.fillRect(x, y + 1, 1, 1);
					if (imgKey.getRGB(x + 1, y + 1) == Color.BLACK.getRGB()) encrGraphics.fillRect(x + 1, y + 1, 1, 1);
				}
                                
			}
		}
                
		encrGraphics.dispose();
		
		return imgEncr;
	}
	
	
        //stacking of key and encrypted images for crating human readable image
        public static BufferedImage stackShares(BufferedImage imgKey, BufferedImage imgEnc)
        {
		if (imgKey == null || imgEnc == null || imgKey.getWidth() != imgEnc.getWidth() || imgKey.getHeight() != imgEnc.getHeight())
                {
                    return null;
                }
		
		// copy key to image
		BufferedImage imgOverlay =  new BufferedImage(imgKey.getWidth(), imgKey.getHeight(), BufferedImage.TYPE_INT_ARGB);
                
		Graphics2D g = imgOverlay.createGraphics();
                
		g.drawImage(imgKey, 0, 0, imgKey.getWidth(), imgKey.getHeight(), 0, 0, imgKey.getWidth(), imgKey.getHeight(), null);
                
		
		// impose the encrypted image on it
		g.drawImage(imgEnc, 0, 0, imgEnc.getWidth(), imgEnc.getHeight(), 0, 0, imgEnc.getWidth(), imgEnc.getHeight(), null);
		
		g.dispose();
		
		return imgOverlay;
	}
	
	
        
        
	//decrypted image creation
        public static BufferedImage generateDecrypteImage(BufferedImage imgKey, BufferedImage imgEnc)
        {
		return generateCleanImage(stackShares(imgKey, imgEnc));
	}
	
        
        
	//gives clear decrypted image
	public static BufferedImage generateCleanImage(BufferedImage imgOverlay)
        {
		if (imgOverlay == null || imgOverlay.getHeight() % 2 != 0 || imgOverlay.getWidth() % 2 != 0) return null;
		
		BufferedImage imgClean = new BufferedImage(imgOverlay.getWidth() / 2, imgOverlay.getHeight() / 2, BufferedImage.TYPE_INT_ARGB);
                
		Graphics2D cleanGraphics = imgClean.createGraphics();
		
		//fill it with a "white"
                
		cleanGraphics.setColor(new Color(255, 255, 255, 0));
                
		cleanGraphics.fillRect(0, 0, imgClean.getWidth(), imgClean.getHeight());
		
		// fill it with the cleaned up picture
		cleanGraphics.setColor(new Color(0, 0, 0, 255));
		
		// go through the picture and write all fully colored 2x2 blocks to the result picture
		for (int yOver = 0, yCln = 0; yOver < imgOverlay.getHeight(); yOver += 2, ++yCln)
                {
			for (int xOver = 0, xCln = 0; xOver < imgOverlay.getWidth(); xOver += 2, ++xCln) 
                        {
				if (imgOverlay.getRGB(xOver, yOver) == Color.BLACK.getRGB() &&  imgOverlay.getRGB(xOver + 1, yOver) == Color.BLACK.getRGB() && 	imgOverlay.getRGB(xOver, yOver + 1) == Color.BLACK.getRGB() && 	imgOverlay.getRGB(xOver + 1, yOver + 1) == Color.BLACK.getRGB()) 
                                {
					cleanGraphics.fillRect(xCln, yCln, 1, 1);
				}
			}
		}
		cleanGraphics.dispose();
		return imgClean;
	}
}
