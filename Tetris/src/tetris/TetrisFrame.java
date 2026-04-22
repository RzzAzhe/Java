package tetris;

import java.awt.BorderLayout;
import javax.swing.JFrame;

/**
 * 主窗口类
 * @author Leslie Leung
 */
public class TetrisFrame extends JFrame {
	private static final long serialVersionUID = 1L;
	
	private GameManager gameManager;
	
	/**
	 * 构造函数
	 */
	public TetrisFrame() {
		setTitle("Tetris");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);
		setLayout(new BorderLayout());
		
		gameManager = GameManager.getInstance();
		gameManager.setMainFrame(this);
		
		configureWindowSize();
		gameManager.setScene(GameManager.SCENE_MENU);
		
		setVisible(true);
	}
	
	private void configureWindowSize() {
		GameConfig config = gameManager.getConfig();
		int cellSize = config.getCellSize();
		int width = cellSize * TetrisPane.COLUMNS + 200;
		int height = cellSize * TetrisPane.ROWS + 100;
		
		setSize(width, height);
		setLocationRelativeTo(null);
	}
	
	public void updateWindowSize() {
		configureWindowSize();
	}
	
	public static void main(String[] args) {
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new TetrisFrame();
			}
		});
	}
}
