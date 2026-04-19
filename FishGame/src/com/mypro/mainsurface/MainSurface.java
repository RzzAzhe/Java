package com.mypro.mainsurface;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.JPanel;

import com.mypro.base.graphics.Bitmap;
import com.mypro.base.graphics.Canvas;
import com.mypro.base.graphics.Matrix;
import com.mypro.base.graphics.Paint;
import com.mypro.basecomponet.AwtMainComponet;
import com.mypro.basecomponet.JMatrix;
import com.mypro.constant.Constant;
import com.mypro.manager.GameInitManager;
import com.mypro.model.GamingInfo;
import com.mypro.model.interfaces.Drawable;

public class MainSurface extends JPanel{
	private static final int TITLE_BAR_HEIGHT = 30;
	private boolean gameInitialized = false;
	private boolean gameStarted = false;
	
	private final static int CHANGE_MODE_UPDATE = 0;
	private final static int CHANGE_MODE_ADD = 1;
	private final static int CHANGE_MODE_REMOVE = 2;
	private HashMap<Integer, ArrayList<Drawable>> picLayer =new HashMap<Integer, ArrayList<Drawable>>();
	private HashMap<Integer, ArrayList<Drawable>> addPicLayer = new HashMap<Integer, ArrayList<Drawable>>(),removePicLayer = new HashMap<Integer, ArrayList<Drawable>>();
	private boolean changeLayer = false;
	private int picLayerId[] = new int[0];
	private Paint paint;
	private OnDrawThread odt;
	public MainSurface() {
		setSize(GamingInfo.getGamingInfo().getScreenWidth(), GamingInfo.getGamingInfo().getScreenHeight());
		paint = canvas.getPaint();
		paint.setAntiAlias(true);
		paint.setDither(true);
		odt = new OnDrawThread(this);
		
	}
	public void action() throws Exception {
		odt.start();
	}
	
	public void startGame() {
		if (!gameStarted) {
			gameStarted = true;
			GamingInfo.getGamingInfo().setCurrentState(GamingInfo.STATE_GAME_SCREEN);
			if (!gameInitialized) {
				gameInitialized = true;
			}
		}
	}
	
	public void showStartScreen() {
		GamingInfo.getGamingInfo().setCurrentState(GamingInfo.STATE_START_SCREEN);
	}
	
	public void showHelpScreen() {
		GamingInfo.getGamingInfo().setCurrentState(GamingInfo.STATE_HELP_SCREEN);
	}
	
	public boolean handleClick(int x, int y) {
		int state = GamingInfo.getGamingInfo().getCurrentState();
		int screenWidth = GamingInfo.getGamingInfo().getScreenWidth();
		int screenHeight = GamingInfo.getGamingInfo().getScreenHeight();
		
		if (state == GamingInfo.STATE_START_SCREEN) {
			int buttonWidth = 200;
			int buttonHeight = 50;
			int buttonX = (screenWidth - buttonWidth) / 2;
			int startButtonY = screenHeight / 2 - 30;
			int helpButtonY = screenHeight / 2 + 40;
			
			if (x >= buttonX && x <= buttonX + buttonWidth &&
				y >= startButtonY && y <= startButtonY + buttonHeight) {
				startGame();
				return true;
			}
			
			if (x >= buttonX && x <= buttonX + buttonWidth &&
				y >= helpButtonY && y <= helpButtonY + buttonHeight) {
				showHelpScreen();
				return true;
			}
		} else if (state == GamingInfo.STATE_HELP_SCREEN) {
			int buttonWidth = 150;
			int buttonHeight = 40;
			int buttonX = (screenWidth - buttonWidth) / 2;
			int buttonY = screenHeight - 80;
			
			if (x >= buttonX && x <= buttonX + buttonWidth &&
				y >= buttonY && y <= buttonY + buttonHeight) {
				showStartScreen();
				return true;
			}
		}
		return false;
	}
	
	private void drawStartScreen(Graphics2D g) {
		int screenWidth = GamingInfo.getGamingInfo().getScreenWidth();
		int screenHeight = GamingInfo.getGamingInfo().getScreenHeight();
		
		Color oceanColor1 = new Color(0, 50, 100);
		
		g.setColor(oceanColor1);
		g.fillRect(0, TITLE_BAR_HEIGHT, screenWidth, screenHeight - TITLE_BAR_HEIGHT);
		
		for (int i = 0; i < 20; i++) {
			int bubbleX = (int)(Math.random() * screenWidth);
			int bubbleY = TITLE_BAR_HEIGHT + (int)(Math.random() * (screenHeight - TITLE_BAR_HEIGHT));
			int bubbleSize = 5 + (int)(Math.random() * 15);
			g.setColor(new Color(255, 255, 255, 50));
			g.fillOval(bubbleX, bubbleY, bubbleSize, bubbleSize);
		}
		
		g.setColor(Color.WHITE);
		g.setFont(new Font("Microsoft YaHei", Font.BOLD, 48));
		String title = "\u6355\u9c7c\u6e38\u620f";
		int titleWidth = g.getFontMetrics().stringWidth(title);
		g.drawString(title, (screenWidth - titleWidth) / 2, screenHeight / 3);
		
		int buttonWidth = 200;
		int buttonHeight = 50;
		int buttonX = (screenWidth - buttonWidth) / 2;
		int startButtonY = screenHeight / 2 - 30;
		int helpButtonY = screenHeight / 2 + 40;
		
		g.setColor(new Color(0, 150, 200));
		g.fillRoundRect(buttonX, startButtonY, buttonWidth, buttonHeight, 10, 10);
		g.setColor(Color.WHITE);
		g.setFont(new Font("Microsoft YaHei", Font.BOLD, 24));
		String startText = "\u5f00\u59cb\u6e38\u620f";
		int startTextWidth = g.getFontMetrics().stringWidth(startText);
		g.drawString(startText, (screenWidth - startTextWidth) / 2, startButtonY + 35);
		
		g.setColor(new Color(100, 150, 50));
		g.fillRoundRect(buttonX, helpButtonY, buttonWidth, buttonHeight, 10, 10);
		g.setColor(Color.WHITE);
		String helpText = "\u6e38\u620f\u8bf4\u660e";
		int helpTextWidth = g.getFontMetrics().stringWidth(helpText);
		g.drawString(helpText, (screenWidth - helpTextWidth) / 2, helpButtonY + 35);
	}
	
	private void drawHelpScreen(Graphics2D g) {
		int screenWidth = GamingInfo.getGamingInfo().getScreenWidth();
		int screenHeight = GamingInfo.getGamingInfo().getScreenHeight();
		
		g.setColor(new Color(30, 30, 50));
		g.fillRect(0, TITLE_BAR_HEIGHT, screenWidth, screenHeight - TITLE_BAR_HEIGHT);
		
		g.setColor(Color.WHITE);
		g.setFont(new Font("Microsoft YaHei", Font.BOLD, 36));
		String title = "\u6e38\u620f\u8bf4\u660e";
		int titleWidth = g.getFontMetrics().stringWidth(title);
		g.drawString(title, (screenWidth - titleWidth) / 2, TITLE_BAR_HEIGHT + 60);
		
		g.setFont(new Font("Microsoft YaHei", Font.PLAIN, 18));
		g.setColor(new Color(200, 200, 200));
		
		int y = TITLE_BAR_HEIGHT + 100;
		int lineHeight = 35;
		int leftMargin = 80;
		
		String[] helpTexts = {
			"\u3010\u6e38\u620f\u73a9\u6cd5\u3011",
			"1. \u70b9\u51fb\u5c4f\u5e55\u4efb\u610f\u4f4d\u7f6e\u53d1\u5c04\u70ae\u5f39\uff0c\u6355\u83b7\u6e38\u52a8\u7684\u9c7c\u7fa4",
			"2. \u4f7f\u7528 + / - \u6309\u94ae\u5207\u6362\u4e0d\u540c\u7b49\u7ea7\u7684\u70ae\u53f0\uff081-7\u7ea7\uff09",
			"3. \u70ae\u53f0\u7b49\u7ea7\u8d8a\u9ad8\uff0c\u70ae\u5f39\u5a01\u529b\u8d8a\u5927\uff0c\u4f46\u6d88\u8017\u91d1\u5e01\u4e5f\u8d8a\u591a",
			"",
			"\u3010\u91d1\u5e01\u7cfb\u7edf\u3011",
			"4. \u6355\u83b7\u4e0d\u540c\u79cd\u7c7b\u7684\u9c7c\u83b7\u5f97\u4e0d\u540c\u6570\u91cf\u7684\u91d1\u5e01",
			"5. \u521d\u59cb\u91d1\u5e01\u4e3a100\uff0c\u91d1\u5e01\u4e0d\u8db3\u65f6\u6e38\u620f\u7ed3\u675f",
			"6. \u6bcf\u9694\u4e00\u6bb5\u65f6\u95f4\u7cfb\u7edf\u4f1a\u81ea\u52a8\u53d1\u653e\u91d1\u5e01",
			"",
			"\u3010\u901a\u5173\u6761\u4ef6\u3011",
			"7. \u6e38\u620f\u8bbe\u6709\u591a\u4e2a\u5173\u5361\uff0c\u6bcf\u4e2a\u5173\u5361\u6709\u4e0d\u540c\u7684\u76ee\u6807",
			"8. \u79ef\u7d2f\u8db3\u591f\u7684\u91d1\u5e01\u6216\u6355\u83b7\u7279\u5b9a\u9c7c\u7c7b\u5373\u53ef\u901a\u5173",
			"9. \u6311\u6218\u66f4\u9ad8\u5206\u6570\uff0c\u6210\u4e3a\u6355\u9c7c\u5927\u5e08\uff01"
		};
		
		for (String text : helpTexts) {
			if (text.isEmpty()) {
				y += lineHeight / 2;
			} else {
				g.drawString(text, leftMargin, y);
				y += lineHeight;
			}
		}
		
		int buttonWidth = 150;
		int buttonHeight = 40;
		int buttonX = (screenWidth - buttonWidth) / 2;
		int buttonY = screenHeight - 80;
		
		g.setColor(new Color(100, 100, 150));
		g.fillRoundRect(buttonX, buttonY, buttonWidth, buttonHeight, 10, 10);
		g.setColor(Color.WHITE);
		g.setFont(new Font("Microsoft YaHei", Font.BOLD, 18));
		String backText = "\u8fd4\u56de";
		int backTextWidth = g.getFontMetrics().stringWidth(backText);
		g.drawString(backText, (screenWidth - backTextWidth) / 2, buttonY + 28);
	}
	
	private void drawTitleBar(Graphics2D g) {
		int screenWidth = GamingInfo.getGamingInfo().getScreenWidth();
		AwtMainComponet.drawTitleBar(g, screenWidth, TITLE_BAR_HEIGHT);
	}

	public void onDraw(Canvas canvas) {
		int state = GamingInfo.getGamingInfo().getCurrentState();
		Graphics2D g = ((JCanvas.JPaint) paint).getGraphics();
		
		drawTitleBar(g);
		
		if (state == GamingInfo.STATE_START_SCREEN) {
			drawStartScreen(g);
		} else if (state == GamingInfo.STATE_HELP_SCREEN) {
			drawHelpScreen(g);
		} else if (state == GamingInfo.STATE_GAME_SCREEN) {
			updatePicLayer(CHANGE_MODE_UPDATE,0,null);
			
			for (int id : picLayerId) {
					for (Drawable drawable : picLayer.get(id)) {
						drawable.onDraw(canvas, paint);
					}
			}
		}
	}

	private synchronized void updatePicLayer(int mode,int layerId,Drawable draw){
		switch(mode){
		case CHANGE_MODE_UPDATE:
			if(changeLayer){
				for(Integer id:addPicLayer.keySet()){
					for(Drawable d:addPicLayer.get(id)){
						if(this.picLayer.get(id)==null){
							this.picLayer.put(id, new ArrayList<Drawable>());
							updateLayerIds(id);
						}
						this.picLayer.get(id).add(d);
					}
				}
				addPicLayer.clear();
				for(Integer id:removePicLayer.keySet()){
					for(Drawable d:removePicLayer.get(id)){
						try {
							this.picLayer.get(id).remove(d);
						} catch (Exception e) {
							System.out.println("Pic layer error:"+id);
						}
						
					}
				}
				removePicLayer.clear();
				changeLayer = false;			
			}
			break;

		case CHANGE_MODE_ADD:
			ArrayList<Drawable> al = addPicLayer.get(layerId);
			if(al==null){
				al = new ArrayList<Drawable>();
				addPicLayer.put(layerId, al);
			}
			al.add(draw);
			changeLayer = true;	
			break;
		case CHANGE_MODE_REMOVE:
			ArrayList<Drawable> al1 = removePicLayer.get(layerId);
			if(al1==null){
				al1 = new ArrayList<Drawable>();
				removePicLayer.put(layerId, al1);
			}
			al1.add(draw);
			changeLayer = true;	
			break;
		}
		
	}
	

	public void putDrawablePic(int layer, Drawable pic) {
		if(pic==null){
			System.out.println("Drawable is null, layer:"+layer);
			return;
		}
		updatePicLayer(CHANGE_MODE_ADD,layer,pic);
	}


	public void removeDrawablePic(int layer, Drawable pic) {
		if(pic==null){
			System.out.println("Drawable is null, layer:"+layer);
			return;
		}
		updatePicLayer(CHANGE_MODE_REMOVE,layer,pic);
	}


	private void updateLayerIds(int newLayerId) {
		if (picLayerId.length == 0) {
			picLayerId = new int[1];
			picLayerId[0] = newLayerId;
		} else {
			int picLayerIdFlag[] = new int[picLayerId.length + 1];
			for (int i = 0; i < picLayerId.length; i++) {
				if (picLayerId[i] > newLayerId) {
					for (int f = picLayerIdFlag.length - 1; f > i; f--) {
						picLayerIdFlag[f] = picLayerId[f - 1];
					}
					picLayerIdFlag[i] = newLayerId;
					break;
				} else {
					picLayerIdFlag[i] = picLayerId[i];
				}
				if (i == picLayerId.length - 1) {
					picLayerIdFlag[picLayerIdFlag.length - 1] = newLayerId;
				}
			}
			this.picLayerId = picLayerIdFlag;
		}
	}

	private JCanvas canvas = new JCanvas();
	@Override
	public synchronized void paint(Graphics g) {
			g.drawImage(canvas.getCanvas(), 0, 0, null);		
	}
	
	public synchronized Canvas lockCanvas() {
			return canvas;		
	}


	
	public void unlockCanvasAndPost(Canvas canvas) {
		repaint();		
	}
	

	private class JCanvas implements Canvas{		

		private BufferedImage canvas = new BufferedImage(GamingInfo.getGamingInfo().getScreenWidth(), GamingInfo.getGamingInfo().getScreenHeight(), BufferedImage.TYPE_4BYTE_ABGR);
		private JPaint paint = new JPaint(canvas);
		
		public Paint getPaint() {
			return paint;
		}
		
		
		public BufferedImage getCanvas() {
			return canvas;
		}


		@Override
		public void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
			if(bitmap == null || bitmap.getImage() == null || matrix == null){
				return;
			}
			this.paint.getGraphics().drawImage(bitmap.getImage(),((JMatrix)matrix).trans, null);
		}
		@Override
		public void drawBitmap(Bitmap bitmap, float x, float y, Paint paint) {
			if(bitmap == null || bitmap.getImage() == null){
				return;
			}
			this.paint.getGraphics().drawImage(bitmap.getImage(),(int)x,(int)y, null);			
		}	
		
		public class JPaint implements Paint{
			Graphics2D graphics;
			public JPaint(BufferedImage canvas){
				graphics = (Graphics2D)canvas.getGraphics();
			}
			
			@Override
			public void setTypeface(Object obj) {
			}

			public Graphics2D getGraphics() {
				return graphics;
			}

			@Override
			public void setAntiAlias(boolean tf) {
				if(tf){
					RenderingHints qualityHints = graphics.getRenderingHints();
					if(qualityHints==null){
						qualityHints = new  RenderingHints(RenderingHints.KEY_ANTIALIASING,              
						  		RenderingHints.VALUE_ANTIALIAS_ON);
						graphics.setRenderingHints(qualityHints);
					}else{
						qualityHints.put(RenderingHints.KEY_ANTIALIASING,               
						  		RenderingHints.VALUE_ANTIALIAS_ON); 
					}				
					qualityHints.put(RenderingHints.KEY_RENDERING,               
							RenderingHints.VALUE_RENDER_QUALITY); 
					 
					qualityHints.put(RenderingHints.KEY_INTERPOLATION,               
							RenderingHints.VALUE_INTERPOLATION_BICUBIC);
					qualityHints.put(RenderingHints.KEY_ALPHA_INTERPOLATION,               
							RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
					qualityHints.put(RenderingHints.KEY_ALPHA_INTERPOLATION,               
							RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
				}
			}

			@Override
			public void setFilterBitmap(boolean tf) {
			}

			@Override
			public void setDither(boolean tf) {
				if(tf){
					RenderingHints qualityHints = graphics.getRenderingHints();
					if(qualityHints==null){
						qualityHints = new  RenderingHints(RenderingHints.KEY_DITHERING,              
						  		RenderingHints.VALUE_DITHER_ENABLE);
						graphics.setRenderingHints(qualityHints);
					}else{
						qualityHints.put(RenderingHints.KEY_DITHERING,               
						  		RenderingHints.VALUE_DITHER_ENABLE); 
					}	
					qualityHints.put(RenderingHints.KEY_RENDERING,               
							RenderingHints.VALUE_RENDER_QUALITY);
				}
			}

			@Override
			public void setTextSize(int size) {
			}

			@Override
			public void setColor(int color) {
			}
			
		}
	}
	
	public class OnDrawThread extends Thread{
		private MainSurface surface;
		private int drawSpeed;
		public OnDrawThread(MainSurface surface){
			super();
			this.surface = surface;
			drawSpeed = 1000/Constant.ON_DRAW_SLEEP;
		}
		
		public void run(){
			super.run();
			Canvas canvas = null;
			while(GamingInfo.getGamingInfo().isGaming()){
				try{
					canvas = lockCanvas();
						if(canvas!=null){
							surface.onDraw(canvas);
						}
				}catch(Exception e){
					e.printStackTrace();
				}finally{
					try{
						unlockCanvasAndPost(canvas);
					}catch(Exception e){
					}
				}
				try{
					Thread.sleep(drawSpeed);
				}catch(Exception e){
					
				}
			}
		}
	}
}
