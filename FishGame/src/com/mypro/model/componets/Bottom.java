package com.mypro.model.componets;

import java.awt.image.BufferedImage;

import com.mypro.base.graphics.Bitmap;
import com.mypro.base.tools.Log;
import com.mypro.manager.ImageManager;
import com.mypro.model.GamingInfo;
/**
 * Bottom bar component
 * @author Leslie Leung
 *
 */
public class Bottom extends Componet{
	private Bitmap pic;
	public Bottom(){
		try{
			pic = ImageManager.getImageMnagaer().getscaleImageByScreenFromAssets("componet/bottom.png");
		}catch(Exception e){
			Log.e("Bottom", e.toString());
			pic = createDefaultBitmap();
		}
		if(pic != null){
			this.setLayout_x(GamingInfo.getGamingInfo().getScreenWidth()/2-getPicWidth()/2);
			this.setLayout_y(GamingInfo.getGamingInfo().getScreenHeight()-getPicHeight());
			this.getPicMatrix().setTranslate(this.getLayout_x(),this.getLayout_y());
		}
	}
	
	private Bitmap createDefaultBitmap(){
		BufferedImage img = new BufferedImage(200, 100, BufferedImage.TYPE_4BYTE_ABGR);
		return new Bitmap(img);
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
