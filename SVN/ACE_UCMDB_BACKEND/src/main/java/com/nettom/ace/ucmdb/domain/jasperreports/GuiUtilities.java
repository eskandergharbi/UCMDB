package com.nettom.ace.ucmdb.domain.jasperreports;

/*
 * Created on Feb 27, 2004
 */

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Window;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.log4j.Logger;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
 

/**
 * This class provides several functions to make GUI generation easier for the developer.
 */
public class GuiUtilities {
	static final Logger log = Logger.getLogger(GuiUtilities.class);
	
	/**
	 * These constants can be used by the implementations to obtain a unique gui style.
	 */
	public final static Dimension BROWSEBTNDIMENSION = new Dimension(23, 23);
	public final static Dimension BUTTONDIMENSION = new Dimension(85, 23);
	public final static Dimension NUMERICFIELDDIMENSION = new Dimension(100, 23);
	public final static Dimension TEXTFIELDDIMENSION = new Dimension(250, 23);
	public final static Dimension TEXTAREADIMENSION = new Dimension(250, 4 * 23);
	public final static Dimension BIGTEXTAREADIMENSION = new Dimension(250, 10 * 23);
	public final static Dimension SMALLTEXTFIELDDIMENSION = new Dimension(150, 23);
	public final static Dimension LABELDIMENSION = new Dimension(100, 23);
	public final static Dimension COMPONENTDIMENSION = new Dimension(100, 23);
	public static final Dimension COMBOBOXDIMENSION = new Dimension(120, 23);
	public static final Dimension PROGRESSBARDIMENSION = new Dimension(100, 19);
	public static final Insets DEFAULT_INSETS = new Insets(5, 5, 5, 5);
 	
	/**
	 * Centers a Window on Screen
	 * 
	 * @param pWindow
	 */
	public static void centerWindowOnScreen(Window pWindow) {
		Dimension dimSize = pWindow.getSize();
		Dimension dimScreen = pWindow.getToolkit().getScreenSize();
		
		pWindow.setLocation((dimScreen.width - dimSize.width) / 2, (dimScreen.height - dimSize.height) / 2);
	}
	
	/**
	 * Check if the Mouse event is a Popup trigger event.
	 */
	public static boolean isPopupTrigger(MouseEvent e) {
		if(System.getProperty("java.version").startsWith("1.4"))
		{
			if(e.getButton() == MouseEvent.BUTTON3)
			{
				return true;
			}
		}
		
		if(e.isPopupTrigger() || e.getModifiers() == MouseEvent.BUTTON3_MASK)
		{
			return true;
		}
		
		return false;
	}
	
	
	 
	 
	
	/**
	 * @param strRgb
	 *            integer that represents a specific RGB Color
	 * @return <code>(int)</color> brighter RGB Color
	 */
	static private int getRGBBrighter(int strRgb) {
		return new Color(strRgb).brighter().getRGB();
	}
	
	/**
	 * @param strRgb
	 *            integer that represents a specific RGB Color
	 * @return <code>(int)</color> darker RGB Color
	 */
	static private int getRGBDarker(int strRgb) {
		return new Color(strRgb).darker().getRGB();
	}
	
	/**
	 * Creates a BufferedImage (which is editable) from an image source.
	 */
	public static BufferedImage createBufferedImage(Image pImage) {
		BufferedImage pResult = new BufferedImage(pImage.getWidth(null), pImage.getHeight(null), BufferedImage.TYPE_INT_RGB);
		pResult.getGraphics().drawImage(pImage, 0, 0, Color.white, (ImageObserver) null);
		
		return pResult;
	}
	
	 
	
	/**
	 * @param strCol
	 *            specific RGB Color to be brightened
	 * @return <code>(Color)</color> brighter RGB Color
	 */
	public static Color getBrighterColor(Color pCol) {
		int r = pCol.getRed();
		int g = pCol.getGreen();
		int b = pCol.getBlue();
		
		/*
		 * From 2D group: 1. black.brighter() should return grey 2. applying brighter to blue will always return blue, brighter 3. non pure color (non zero rgb) will eventually return white
		 */
		double FACTOR = 0.7;
		int i = (int) (30.0 / (1.0 - FACTOR));
		if(r == 0 && g == 0 && b == 0)
		{
			return new Color(i, i, i);
		}
		if(r > -1 && r < i)
			r = i;
		if(g > -1 && g < i)
			g = i;
		if(b > -1 && b < i)
			b = i;
		
		return new Color(Math.min((int) (r / FACTOR), 255), Math.min((int) (g / FACTOR), 255), Math.min((int) (b / FACTOR), 255));
	}
	
	 
	/**
	 * @param pField
	 * @return
	 */
	public static Window getParentWindow(Component comp) {
		while (comp != null && !(comp instanceof Window))
		{
			comp = comp.getParent();
		}
		
		return (Window) comp;
	}
	
 
	
	/**
	 * @param startDate
	 */
	/*public static void setDefaultSize(TDatePicker startDate) {
		setAllSizes(startDate, SMALLTEXTFIELDDIMENSION);
	}*/
	
	/*public static URL getUrlImage(String name) {
		URL urlImage = findResource(name);
		return urlImage;
	}
	*/
	
	public static URL getUrlImage(String name) {
	    if (name == null || name.isEmpty()) {
	        log.error("Image name is null or empty.");
	        return null;
	    }
	    try {
	        Path imagePath = Paths.get("resources/static/"+name);
	        Resource resource = new UrlResource(imagePath.toUri());
	        return resource.getURL();
	    } catch (Exception e) {
	        log.error("Error retrieving image URL for: " + name, e);
	        return null;
	    }
	}

	public static URL findResource(String name) {
		URL url = null;
		try
		{

            Path imagePath = Paths.get(name);
            Resource resource = new UrlResource(imagePath.toUri());
            url=resource.getURL() ;
			 
		}
		catch(Exception e)
		{
			log.error(e.getMessage(),e);
		}
		return url;
	}
	
	public static URL findContextResource(String name){
		URL url = null;
		try
		{
			if(Thread.currentThread()==null){
				log.error("Error finding Context Resource current thread is null");
				return null;
			}
			
			if(Thread.currentThread().getContextClassLoader()==null){
				log.error("Error finding Context Resource current thread Context Class Loader is null");
				return null;
			}
			return 	Thread.currentThread().getContextClassLoader().getResource(name);
		}
		catch(Exception e)
		{
			log.error(e);
		}
		return url;
	}
	
	public enum LAF {
		METAL, WINDOWS, MOTIF, SAND
	};
	
	public static void setLookAndFeel(LAF laf) {
		
		String s_strLookAndFeel = "";
		
		if(laf == LAF.METAL)
		{
			s_strLookAndFeel = "javax.swing.plaf.metal.MetalLookAndFeel";
			//javax.swing.plaf.metal.MetalLookAndFeel.setCurrentTheme(new PlainFontTheme());
		}
		
		 
		
		else if(laf == LAF.SAND)
		{
			s_strLookAndFeel = "javax.swing.plaf.metal.MetalLookAndFeel";
			//javax.swing.plaf.metal.MetalLookAndFeel.setCurrentTheme(new SandTheme());
		}
		
		 
	}
	 
 
	
}