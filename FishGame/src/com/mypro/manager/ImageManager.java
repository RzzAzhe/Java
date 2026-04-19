package com.mypro.manager;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

import javax.imageio.ImageIO;

import org.xmlpull.v1.XmlPullParser;

import com.mypro.base.graphics.Bitmap;
import com.mypro.manager.ImageConfig.ActConfig;
import com.mypro.model.GamingInfo;
import com.mypro.tools.LogTools;

public class ImageManager {
	private static ImageManager manager;
	private ImageManager(){
		
	}
	public static ImageManager getImageMnagaer(){
		if(manager == null){
			manager = new ImageManager();
		}
		return manager;
	}
	public float scaleNum = 1;
	public float fishScaleNum = 1;
	private Bitmap baseImageCache;
	private String baseImageString;

	public void clearImageCache(){
		baseImageCache = null;
		baseImageString = null;
	}

	public void initManager(){
		int len  = GamingInfo.getGamingInfo().getScreenHeight();
		if(len<=500){
			scaleNum = 0.75f;
			fishScaleNum = 0.5f;
		}
	}

	public ImageConfig createImageConfigByPlist(
			String configFileName) {
		ImageConfig config = new ImageConfig();
		try {
			XmlPullParser xml = XmlManager.getXmlParser(configFileName, "UTF-8");
			if(xml==null){
				throw new Exception("ImageManager: xml file is null!");
			}
			config.setSrcImageFileName(configFileName);
			while (GamingInfo.getGamingInfo().isGaming()) {
				XmlManager.gotoTagByTagName(xml, "key");
				String value = XmlManager.getValueByCurrentTag(xml);
				if (value != null) {
					if (value.equals("texture")) {
						setScaleInfo(xml, config);
					} else if (value.equals("frames")) {
						XmlManager.gotoTagByTagName(xml, "dict");
						getCutImageInfo(xml, config);
						break;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return config;
	}



	private void setScaleInfo(XmlPullParser xml,ImageConfig config){
		XmlManager.gotoTagByTagName(xml, "key");
		String mode = XmlManager.getValueByCurrentTag(xml);
		XmlManager.gotoTagByTagName(xml, "integer");
		if (mode.equals("width")) {
			config.setSrcImageWidth(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
		} else if (mode.equals("height")) {
			config.setSrcImageHeight(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
		}
		XmlManager.gotoTagByTagName(xml, "key");
		mode = XmlManager.getValueByCurrentTag(xml);
		XmlManager.gotoTagByTagName(xml, "integer");
		if (mode.equals("width")) {
			config.setSrcImageWidth(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
		} else if (mode.equals("height")) {
			config.setSrcImageHeight(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
		}
	}

	private synchronized Bitmap scaledSrcBitmap(ImageConfig config) {
		try {
			if(this.baseImageString!=null&&this.baseImageString.equals(config.getSrcImageFileName())){
				return this.baseImageCache;
			}else{	
				if(this.baseImageCache!=null){
					this.baseImageCache=null;
					System.gc();
				}				
				this.baseImageCache = getBitmapByAssets(config.getSrcImageFileName() + ".png");
				this.baseImageString = config.getSrcImageFileName();

				return this.baseImageCache;
			}			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	private void getCutImageInfo(XmlPullParser xml,
			ImageConfig config) {
		String imageName = null;
		while (GamingInfo.getGamingInfo().isGaming()&&XmlManager.gotoTagByTagName(xml, "key")) {
			imageName = XmlManager.getValueByCurrentTag(xml);
			if (XmlManager.gotoTagByTagName(xml, "dict")) {
				ActConfig actConfig = getActConfig(xml);
				config.getAllActs().put(imageName,actConfig);
				actConfig.setImageName(imageName);
				actConfig.setConfig(config);
			}
		}
	}

	private ActConfig getActConfig(XmlPullParser xml){
		ActConfig imageConfig = new ActConfig();
		XmlManager.gotoTagByTagName(xml, "integer");
		imageConfig.setImageX(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
		XmlManager.gotoTagByTagName(xml, "integer");
		imageConfig.setImageY(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
		XmlManager.gotoTagByTagName(xml, "integer");
		imageConfig.setImageWidth(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
		XmlManager.gotoTagByTagName(xml, "integer");
		imageConfig.setImageHeight(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
		XmlManager.gotoTagByTagName(xml, "real");
		imageConfig.setOffsetX(Float.parseFloat(XmlManager.getValueByCurrentTag(xml)));
		XmlManager.gotoTagByTagName(xml, "real");
		imageConfig.setOffsetY(Float.parseFloat(XmlManager.getValueByCurrentTag(xml)));
		XmlManager.gotoTagByTagName(xml, "integer");
		imageConfig.setOriginalWidth(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
		XmlManager.gotoTagByTagName(xml, "integer");
		imageConfig.setOriginalHeight(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
		return imageConfig;
	}
	

	private Bitmap getImage(ActConfig config, Bitmap src,float proportion) {	
		BufferedImage newImage = new BufferedImage(config.getOriginalWidth(), config.getOriginalHeight(), BufferedImage.TYPE_4BYTE_ABGR);
		Graphics g = newImage.getGraphics();
		g.drawImage(
				src.getImage(), 
				(int)(config.getOriginalWidth() / 2 + config.getOffsetX() - config.getImageWidth()/ 2), 
				(int)(config.getOriginalHeight() / 2 - config.getOffsetY() - config.getImageHeight() / 2), 
				(int)(config.getOriginalWidth() / 2 + config.getOffsetX() - config.getImageWidth()/ 2)+config.getImageWidth(), 
				(int)(config.getOriginalHeight() / 2 - config.getOffsetY() - config.getImageHeight() / 2)+config.getImageHeight(), 
				config.getImageX(),
				config.getImageY(), 
				config.getImageX()+config.getImageWidth(), 
				config.getImageY()+config.getImageHeight(), 
				null
				);
		return new Bitmap(newImage);
	}

	public Bitmap[] getImagesByActConfigs(ActConfig[] configs,float proportion){
		Bitmap []imgs = new Bitmap[configs.length];
		Bitmap src = null;
		String srcFileName = null;
		for(int i =0;i<configs.length;i++){
			if(srcFileName==null||!srcFileName.equals(configs[i].getConfig().getSrcImageFileName())){
				srcFileName = configs[i].getConfig().getSrcImageFileName();							
				src = scaledSrcBitmap(configs[i].getConfig());			
			}
			imgs[i] = getImage(configs[i],src,proportion);
		}
		src = null;
		System.gc();
		return imgs;
	}

	public HashMap<String,Bitmap> getImagesMapByImageConfig(ImageConfig config,float proportion){
		HashMap<String,Bitmap> allAct = new HashMap<String,Bitmap>();
		try{
			Bitmap src = scaledSrcBitmap(config);
			for(ActConfig act : config.getAllActs().values()){
				allAct.put(act.getImageName(), getImage(act,src,proportion));
			}
		}catch(Exception e){
			LogTools.doLogForException(e);
		}
		return allAct;
	}
	

	public Bitmap rotateImage(int angle,Bitmap newImage){
		AffineTransform trans = new AffineTransform();
	    trans.rotate(Math.toRadians(angle), newImage.getWidth()/2, newImage.getHeight()/2);
	    BufferedImage img = new BufferedImage(newImage.getWidth(), newImage.getHeight(), BufferedImage.TYPE_4BYTE_ABGR);
		Graphics2D g = (Graphics2D) img.getGraphics();

		g.drawImage(newImage.getImage(), trans, null);
		return new Bitmap(img);
	}
	

	public Bitmap scaleImageByScreen(Bitmap src){
		AffineTransform trans = new AffineTransform();
	    trans.scale(scaleNum, scaleNum);
	    BufferedImage img = new BufferedImage((int)(src.getWidth()*scaleNum), (int)(src.getHeight()*scaleNum), BufferedImage.TYPE_4BYTE_ABGR);
		Graphics2D g = (Graphics2D) img.getGraphics();

		g.drawImage(src.getImage(), trans, null);
		return new Bitmap(img);
	}

	public Bitmap sacleImageByWidthAndHeight(Bitmap src,int width,int height){
		AffineTransform trans = new AffineTransform();
	    trans.scale(width*1f/src.getWidth(), height*1f/src.getHeight());
	    BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_4BYTE_ABGR);
		Graphics2D g = (Graphics2D) img.getGraphics();

		g.drawImage(src.getImage(), trans, null);
		return new Bitmap(img);
	}

	public Bitmap getBitmapByAssets(String imageName)throws Exception{
		try {
			File file = new File(imageName);
			if(!file.exists()){
				throw new IOException("Image file not found: " + file.getAbsolutePath());
			}
			BufferedImage img = ImageIO.read(file);
			if(img == null){
				throw new IOException("Failed to read image file: " + file.getAbsolutePath());
			}
			return new Bitmap(img);
		} catch (IOException e) {
			LogTools.doLogForException(e);
			throw e;
		}
	}

	public Bitmap getscaleImageByScreenFromAssets(String imageName)throws Exception{
		try {
			return scaleImageByScreen(getBitmapByAssets(imageName));
		} catch (IOException e) {
			throw e;
		}
	}
	
}
