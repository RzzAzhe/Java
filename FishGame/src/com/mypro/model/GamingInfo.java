package com.mypro.model;

import java.util.ArrayList;

import com.mypro.mainsurface.MainSurface;
import com.mypro.manager.ShoalManager;
//import com.mypro.manager.SoundManager;
import com.mypro.model.fish.Fish;

//��Ϸ������һЩ��Ҫ���õı���
public class GamingInfo {
	public static final int STATE_START_SCREEN = 0;
	public static final int STATE_GAME_SCREEN = 1;
	public static final int STATE_HELP_SCREEN = 2;
	
	private int screenWidth;
	private int screenHeight;
	private static GamingInfo gameInfo; // ����ģʽ��Ҫ
	private boolean isGaming; // �Ƿ�����Ϸ״̬
	private boolean isPause;//�Ƿ�����ͣ״̬
	private int currentState = STATE_START_SCREEN; // ��ǰ��Ļ״̬
	private MainSurface surface; // ����Ļ
	private ArrayList<Fish> fish = new ArrayList<Fish>(); // ���е���
	private ShoalManager shoalManager; // ��Ⱥ������
	private float cannonLayoutX;			//������תX����
	private float cannonLayoutY;			//������תY����
	private int score = 100;				//��ǰ�ķ�
	
	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	/**
	 * ���GamingInfoʵ��
	 */
	public static void clearGameInfo() {
		gameInfo = null;
	}

	private GamingInfo() {
	}

	public static GamingInfo getGamingInfo() {
		if (gameInfo == null) {
			gameInfo = new GamingInfo();
		}
		return gameInfo;
	}

	public boolean isGaming() {
		return isGaming;
	}

	public void setGaming(boolean isGaming) {
		this.isGaming = isGaming;
	}

	public ArrayList<Fish> getFish() {
		return fish;
	}

	public void setFish(ArrayList<Fish> fish) {
		this.fish = fish;
	}

	public MainSurface getSurface() {
		return surface;
	}

	public void setSurface(MainSurface surface) {
		this.surface = surface;
	}

	public ShoalManager getShoalManager() {
		return shoalManager;
	}

	public void setShoalManager(ShoalManager shoalManager) {
		this.shoalManager = shoalManager;
	}

	public int getScreenWidth() {
		return screenWidth;
	}

	public void setScreenWidth(int screenWidth) {
		this.screenWidth = screenWidth;
	}

	public int getScreenHeight() {
		return screenHeight;
	}

	public void setScreenHeight(int screenHeight) {
		this.screenHeight = screenHeight;
	}

	public float getCannonLayoutX() {
		return cannonLayoutX;
	}

	public void setCannonLayoutX(float cannonLayoutX) {
		this.cannonLayoutX = cannonLayoutX;
	}

	public float getCannonLayoutY() {
		return cannonLayoutY;
	}

	public void setCannonLayoutY(float cannonLayoutY) {
		this.cannonLayoutY = cannonLayoutY;
	}

	public boolean isPause() {
		return isPause;
	}

	public void setPause(boolean isPause) {
		this.isPause = isPause;
	}

	public int getCurrentState() {
		return currentState;
	}

	public void setCurrentState(int currentState) {
		this.currentState = currentState;
	}
	
}
