package com.mypro.model.componets;

import java.awt.image.BufferedImage;
import java.util.HashMap;

import com.mypro.base.graphics.Bitmap;
import com.mypro.base.graphics.Canvas;
import com.mypro.base.graphics.Paint;
import com.mypro.manager.ImageManager;
import com.mypro.model.GamingInfo;
import com.mypro.tools.LogTools;

/**
 * Score display bar
 * @author Leslie Leung
 *
 */
public class BottomGold extends Componet{
	private int gold;
	private int[] num_index = new int[1];
	private Bitmap pic;
	private Bitmap[] num;
	private int numShowX,numShowY;
	private int numPicWidth;
	private Bitmap defaultBitmap;
	
	public BottomGold(int layoutX,int layoutY){
		defaultBitmap = createDefaultBitmap();
		try {
			initNum();
			pic = ImageManager.getImageMnagaer().getscaleImageByScreenFromAssets("componet/bottom_gold.png");
		} catch (Exception e) {
			LogTools.doLogForException(e);
			if(pic == null){
				pic = defaultBitmap;
			}
		}
		this.setLayout_x(layoutX);
		this.setLayout_y(layoutY);
		if(pic != null){
			numShowX = layoutX+pic.getWidth()/3;
			numShowY = layoutY+pic.getHeight()/4;
		}
		if(num != null && num[0] != null){
			numPicWidth = num[0].getWidth();
		}
		this.getPicMatrix().setTranslate(this.getLayout_x(),this.getLayout_y());
	}
	
	private Bitmap createDefaultBitmap(){
		BufferedImage img = new BufferedImage(100, 50, BufferedImage.TYPE_4BYTE_ABGR);
		return new Bitmap(img);
	}
	
	/**
	 * 初始化显示的数字
	 */
	private void initNum(){
		try{
			HashMap<String,Bitmap> allNum = ImageManager.getImageMnagaer().getImagesMapByImageConfig(ImageManager.getImageMnagaer().createImageConfigByPlist("componet/num_gold"),ImageManager.getImageMnagaer().scaleNum);
			StringBuffer numFullName = new StringBuffer();
			String numName = "num_";
			num = new Bitmap[10];
			for(int num = 0;num<10&&GamingInfo.getGamingInfo().isGaming();num++){
				numFullName.delete(0, numFullName.length());
				numFullName.append(numName+num+".png");
				Bitmap bmp = allNum.get(numFullName.toString());
				this.num[num] = (bmp != null) ? bmp : defaultBitmap;
			}
		}catch(Exception e){
			LogTools.doLogForException(e);
			num = new Bitmap[10];
			for(int i=0;i<10;i++){
				num[i] = defaultBitmap;
			}
		}
	}
	@Override
	public void onDraw(Canvas canvas, Paint paint) {
		super.onDraw(canvas, paint);
		if(GamingInfo.getGamingInfo().getScore()!=gold){
			gold = GamingInfo.getGamingInfo().getScore();
			updateNumIndex();
		}
		if(num != null && num_index != null){
			for(int i=0;i<num_index.length;i++){
				int idx = num_index[i];
				if(idx >= 0 && idx < num.length && num[idx] != null){
					canvas.drawBitmap(num[idx], numShowX+(i*numPicWidth), numShowY, paint);
				}
			}
		}
	}
	/**
	 * 更新数字索引
	 */
	private void updateNumIndex(){
		String numStr = gold+"";
		num_index = new int[numStr.length()];
		int index = 0;
		for(char n:numStr.toCharArray()){
			num_index[index] = n-48;
			index++;
		}		
	}	
	
	public Bitmap getCurrentPic() {
		return pic;
	}

	public int getPicWidth() {
		if(pic == null) return 0;
		return pic.getWidth();
	}

	public int getPicHeight() {
		if(pic == null) return 0;
		return pic.getHeight();
	}

}
