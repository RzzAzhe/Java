package tetris;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class GameManager {
	private static GameManager instance;
	
	private JFrame mainFrame;
	private GameConfig config;
	private GameState state;
	
	public static final int SCENE_MENU = 0;
	public static final int SCENE_GAME = 1;
	public static final int SCENE_SETTINGS = 2;
	public static final int SCENE_GAME_OVER = 3;
	
	private int currentScene;
	
	private MenuPanel menuPanel;
	private TetrisPane gamePanel;
	private SettingsPanel settingsPanel;
	private GameOverPanel gameOverPanel;
	
	private GameManager() {
		config = new GameConfig();
		state = new GameState();
		currentScene = SCENE_MENU;
	}
	
	public static GameManager getInstance() {
		if (instance == null) {
			instance = new GameManager();
		}
		return instance;
	}
	
	public void setMainFrame(JFrame frame) {
		this.mainFrame = frame;
	}
	
	public GameConfig getConfig() {
		return config;
	}
	
	public GameState getState() {
		return state;
	}
	
	public JFrame getMainFrame() {
		return mainFrame;
	}
	
	public int getCurrentScene() {
		return currentScene;
	}
	
	public void setScene(int sceneType) {
		if (mainFrame == null) {
			return;
		}
		
		JPanel currentPanel = getCurrentPanel();
		if (currentPanel != null) {
			mainFrame.remove(currentPanel);
		}
		
		JPanel newPanel = getPanelForScene(sceneType);
		if (newPanel != null) {
			mainFrame.add(newPanel);
			mainFrame.revalidate();
			mainFrame.repaint();
			newPanel.requestFocusInWindow();
		}
		
		currentScene = sceneType;
	}
	
	private JPanel getCurrentPanel() {
		switch (currentScene) {
			case SCENE_MENU:
				return menuPanel;
			case SCENE_GAME:
				return gamePanel;
			case SCENE_SETTINGS:
				return settingsPanel;
			case SCENE_GAME_OVER:
				return gameOverPanel;
			default:
				return null;
		}
	}
	
	private JPanel getPanelForScene(int sceneType) {
		switch (sceneType) {
			case SCENE_MENU:
				if (menuPanel == null) {
					menuPanel = new MenuPanel();
				}
				return menuPanel;
				
			case SCENE_GAME:
				if (gamePanel == null) {
					gamePanel = new TetrisPane();
				}
				gamePanel.resetGame();
				state.reset();
				state.startGame();
				return gamePanel;
				
			case SCENE_SETTINGS:
				if (settingsPanel == null) {
					settingsPanel = new SettingsPanel();
				}
				return settingsPanel;
				
			case SCENE_GAME_OVER:
				if (gameOverPanel == null) {
					gameOverPanel = new GameOverPanel();
				}
				return gameOverPanel;
				
			default:
				return null;
		}
	}
	
	public void startNewGame() {
		setScene(SCENE_GAME);
	}
	
	public void showMenu() {
		setScene(SCENE_MENU);
	}
	
	public void showSettings() {
		setScene(SCENE_SETTINGS);
	}
	
	public void showGameOver() {
		state.endGame();
		setScene(SCENE_GAME_OVER);
	}
}