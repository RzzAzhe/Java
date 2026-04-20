package com.mypro.base.graphics;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Bitmap implements Serializable{
	private BufferedImage image;
	public Bitmap(BufferedImage image){
		this.image = image;
	}
	
	public Image getImage() {
		return image;
	}

	public int getWidth() {
		if(image == null) return 0;
		return image.getWidth(null);
	}

	public int getHeight() {
		if(image == null) return 0;
		return image.getHeight(null);
	}
	
	public static Bitmap createScaledBitmap(Bitmap src,int width,int height,boolean tf){
		if(src == null || src.image == null){
			return new Bitmap(new BufferedImage(width, height, BufferedImage.TYPE_4BYTE_ABGR));
		}
		BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_4BYTE_ABGR);
		Graphics g = img.getGraphics();
		g.drawImage(src.image, 0, 0, width, height, 0, 0, src.getWidth(), src.getHeight(), null);
		return new Bitmap(img);
	}

	public static Bitmap createBitmap(Bitmap src){
		if(src == null){
			return new Bitmap(null);
		}
		return src.copy();
	}
	
	public Bitmap copy(){
		if(image == null){
			return new Bitmap(null);
		}
		BufferedImage newImage = new BufferedImage(this.getWidth(), this.getHeight(), BufferedImage.TYPE_4BYTE_ABGR);
		Graphics g = newImage.getGraphics();
		g.drawImage(this.image, 0, 0, null);
		return new Bitmap(newImage);
	}
	
	public int getPixel(int x,int y){
		if(image == null) return 0;
		if(x < 0 || x >= getWidth() || y < 0 || y >= getHeight()) return 0;
		return image.getRGB(x, y);
	}
	
	public void setPixel(int x,int y,int color){
		if(image == null) return;
		if(x < 0 || x >= getWidth() || y < 0 || y >= getHeight()) return;
		image.setRGB(x, y, color);
	}
}