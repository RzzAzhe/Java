package com.mypro.basecomponet;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.JFrame;

import com.mypro.mainsurface.MainSurface;
import com.mypro.manager.CannonManager;
import com.mypro.manager.GameInitManager;
import com.mypro.manager.LayoutManager;
import com.mypro.model.GamingInfo;

public class AwtMainComponet{
	private static Point initialClick;
	private static JFrame frame;
	private static MainSurface mainSurface;
	private static boolean isMaximized = false;
	private static Rectangle normalBounds;
	
	private static final int TITLE_BAR_HEIGHT = 40;
	private static final int BUTTON_WIDTH = 50;
	private static final int BUTTON_HEIGHT = 40;
	private static int hoveredButton = -1;
	
	public static void main(String[] args) throws Exception  {
		Toolkit tool = Toolkit.getDefaultToolkit();
		Dimension d = tool.getScreenSize();
		frame = new JFrame();
        GamingInfo.getGamingInfo().setGaming(true);
        GamingInfo.getGamingInfo().setScreenWidth(1280);
    	GamingInfo.getGamingInfo().setScreenHeight(800);
    	GamingInfo.getGamingInfo().setCurrentState(GamingInfo.STATE_START_SCREEN);
    	frame.setSize(GamingInfo.getGamingInfo().getScreenWidth(), GamingInfo.getGamingInfo().getScreenHeight());
    	frame.setUndecorated(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		mainSurface = new MainSurface();
		GamingInfo.getGamingInfo().setSurface(mainSurface);
		frame.setContentPane(mainSurface);
		frame.setVisible(true);
		
		frame.addMouseListener(new MouseListener() {
			@Override
			public void mouseReleased(MouseEvent e) {
			}
			
			@Override
			public void mousePressed(MouseEvent e) {
				initialClick = e.getPoint();
				
				int x = e.getX();
				int y = e.getY();
				int frameWidth = frame.getWidth();
				
				if (y < TITLE_BAR_HEIGHT) {
					if (x >= frameWidth - BUTTON_WIDTH * 3 && x < frameWidth - BUTTON_WIDTH * 2) {
						minimizeWindow();
						return;
					} else if (x >= frameWidth - BUTTON_WIDTH * 2 && x < frameWidth - BUTTON_WIDTH) {
						maximizeWindow();
						return;
					} else if (x >= frameWidth - BUTTON_WIDTH) {
						closeWindow();
						return;
					}
				}
				
				int currentState = GamingInfo.getGamingInfo().getCurrentState();
				if (currentState == GamingInfo.STATE_START_SCREEN || currentState == GamingInfo.STATE_HELP_SCREEN) {
					if (mainSurface.handleClick(x, y)) {
						if (GamingInfo.getGamingInfo().getCurrentState() == GamingInfo.STATE_GAME_SCREEN) {
							startGameInit();
						}
						return;
					}
				}
				
				if(GameInitManager.getGameInitManager().isIniting()){
					return ;
				}
				if(!LayoutManager.getLayoutManager().onClick(e.getX(), e.getY())){
					CannonManager.getCannonManager().shot(e.getX(),  e.getY());
				}
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
			}
			
			@Override
			public void mouseEntered(MouseEvent e) {
			}
			
			@Override
			public void mouseClicked(MouseEvent e) {
			}
		});
		
		frame.addMouseMotionListener(new MouseMotionListener() {
			@Override
			public void mouseMoved(MouseEvent e) {
				int x = e.getX();
				int y = e.getY();
				int frameWidth = frame.getWidth();
				
				if (y < TITLE_BAR_HEIGHT) {
					if (x >= frameWidth - BUTTON_WIDTH * 3 && x < frameWidth - BUTTON_WIDTH * 2) {
						hoveredButton = 0;
					} else if (x >= frameWidth - BUTTON_WIDTH * 2 && x < frameWidth - BUTTON_WIDTH) {
						hoveredButton = 1;
					} else if (x >= frameWidth - BUTTON_WIDTH) {
						hoveredButton = 2;
					} else {
						hoveredButton = -1;
					}
				} else {
					hoveredButton = -1;
				}
			}
			
			@Override
			public void mouseDragged(MouseEvent e) {
				if (isMaximized) {
					return;
				}
				if (initialClick != null && initialClick.y < TITLE_BAR_HEIGHT) {
					int x = frame.getLocation().x + e.getX() - initialClick.x;
					int y = frame.getLocation().y + e.getY() - initialClick.y;
					frame.setLocation(x, y);
				}
			}
		});
		
		mainSurface.action();
	}
	
	private static void startGameInit() {
    	new Thread(new Runnable(){
			public void run() {
				GameInitManager.getGameInitManager().init();
			}
    	}).start();
	}
	
	private static void minimizeWindow() {
		frame.setState(JFrame.ICONIFIED);
	}
	
	private static void maximizeWindow() {
		if (isMaximized) {
			frame.setBounds(normalBounds);
			isMaximized = false;
		} else {
			normalBounds = frame.getBounds();
			Toolkit toolkit = Toolkit.getDefaultToolkit();
			Dimension screenSize = toolkit.getScreenSize();
			frame.setBounds(0, 0, screenSize.width, screenSize.height);
			isMaximized = true;
		}
	}
	
	private static void closeWindow() {
		GameInitManager.getGameInitManager().stop();
		System.exit(0);
	}
	
	public static void drawTitleBar(Graphics g, int width, int height) {
		g.setColor(new java.awt.Color(40, 40, 60));
		g.fillRect(0, 0, width, TITLE_BAR_HEIGHT);
		
		g.setColor(new java.awt.Color(60, 60, 80));
		g.drawLine(0, TITLE_BAR_HEIGHT - 1, width, TITLE_BAR_HEIGHT - 1);
		
		g.setColor(java.awt.Color.WHITE);
		g.setFont(new java.awt.Font("Microsoft YaHei", java.awt.Font.BOLD, 16));
		g.drawString("捕鱼游戏", 15, 27);
		
		int buttonX = width - BUTTON_WIDTH * 3;
		
		java.awt.Color minimizeColor = (hoveredButton == 0) ? new java.awt.Color(80, 80, 100) : new java.awt.Color(60, 60, 80);
		g.setColor(minimizeColor);
		g.fillRect(buttonX, 0, BUTTON_WIDTH, BUTTON_HEIGHT);
		g.setColor(new java.awt.Color(80, 80, 100));
		g.drawLine(buttonX, 0, buttonX, BUTTON_HEIGHT);
		g.setColor(java.awt.Color.WHITE);
		g.fillRect(buttonX + 12, 18, BUTTON_WIDTH - 24, 4);
		
		buttonX += BUTTON_WIDTH;
		java.awt.Color maximizeColor = (hoveredButton == 1) ? new java.awt.Color(80, 80, 100) : new java.awt.Color(60, 60, 80);
		g.setColor(maximizeColor);
		g.fillRect(buttonX, 0, BUTTON_WIDTH, BUTTON_HEIGHT);
		g.setColor(new java.awt.Color(80, 80, 100));
		g.drawLine(buttonX, 0, buttonX, BUTTON_HEIGHT);
		g.setColor(java.awt.Color.WHITE);
		if (isMaximized) {
			g.drawRect(buttonX + 12, 10, BUTTON_WIDTH - 26, BUTTON_HEIGHT - 22);
			g.drawRect(buttonX + 16, 8, BUTTON_WIDTH - 26, BUTTON_HEIGHT - 22);
		} else {
			g.drawRect(buttonX + 12, 10, BUTTON_WIDTH - 24, BUTTON_HEIGHT - 20);
		}
		
		buttonX += BUTTON_WIDTH;
		java.awt.Color closeColor = (hoveredButton == 2) ? new java.awt.Color(220, 50, 50) : new java.awt.Color(200, 40, 40);
		g.setColor(closeColor);
		g.fillRect(buttonX, 0, BUTTON_WIDTH, BUTTON_HEIGHT);
		g.setColor(new java.awt.Color(80, 80, 100));
		g.drawLine(buttonX, 0, buttonX, BUTTON_HEIGHT);
		g.setColor(java.awt.Color.WHITE);
		g.drawLine(buttonX + 15, 12, buttonX + BUTTON_WIDTH - 15, BUTTON_HEIGHT - 12);
		g.drawLine(buttonX + BUTTON_WIDTH - 15, 12, buttonX + 15, BUTTON_HEIGHT - 12);
	}

}
