package tetris;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Arrays;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;

/**
 * 俄罗斯方块游戏面板
 * @author Leslie Leung
 */
public class TetrisPane extends JPanel {
	public static final int ROWS = 20;
	public static final int COLUMNS = 16;
	
	public static final int I_SHAPED = 0;
	public static final int S_SHAPED = 1;
	public static final int T_SHAPED = 2;
	public static final int Z_SHAPED = 3;
	public static final int L_SHAPED = 4;
	public static final int O_SHAPED = 5;
	public static final int J_SHAPED = 6;
	
	public static final int KIND = 7;
	public static final int INIT_SPEED = 1000;
	
	private static int randomNum = 0;
	
	private GameManager gameManager;
	private GameConfig config;
	private GameState state;
	
	private Random random;
	private Tetromino currentTetromino;
	private Cell[][] wall;
	private Timer autoDrop;
	private KeyControl keyListener;
	private Timer updateTimer;
	
	private JPanel infoPanel;
	private JLabel scoreLabel;
	private JLabel levelLabel;
	private JLabel linesLabel;
	private JLabel timeLabel;
	private JLabel nextPieceLabel;
	private JLabel controlsLabel;
	
	private static final Color BACKGROUND_COLOR = new Color(230, 235, 245);
	private static final Color GRID_COLOR = new Color(210, 220, 240);
	private static final Color INFO_PANEL_COLOR = new Color(245, 247, 250);
	private static final Color LABEL_COLOR = new Color(100, 120, 255);
	private static final Color VALUE_COLOR = new Color(80, 80, 100);
	
	private static final String FONT_NAME = "Microsoft YaHei";
	
	/**
	 * 构造函数
	 */
	public TetrisPane() {
		gameManager = GameManager.getInstance();
		config = gameManager.getConfig();
		state = gameManager.getState();
		
		setBackground(BACKGROUND_COLOR);
		setLayout(new BorderLayout());
		
		random = new Random();
		wall = new Cell[ROWS][COLUMNS];
		autoDrop = new Timer();
		keyListener = new KeyControl();
		
		initInfoPanel();
		setupLayout();
		
		setFocusable(true);
		addKeyListener(keyListener);
	}
	
	private void initInfoPanel() {
		infoPanel = new JPanel();
		infoPanel.setBackground(INFO_PANEL_COLOR);
		infoPanel.setPreferredSize(new Dimension(180, 0));
		infoPanel.setLayout(null);
		infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		
		int y = 20;
		int labelHeight = 40;
		int gap = 15;
		
		scoreLabel = createInfoLabel(getScoreText(), "0", y);
		y += labelHeight + gap;
		
		levelLabel = createInfoLabel(getLevelText(), "1", y);
		y += labelHeight + gap;
		
		linesLabel = createInfoLabel(getLinesText(), "0", y);
		y += labelHeight + gap;
		
		timeLabel = createInfoLabel(getTimeText(), "00:00", y);
		y += labelHeight + gap;
		
		nextPieceLabel = createInfoLabel(getNextText(), "", y);
		nextPieceLabel.setVerticalAlignment(SwingConstants.TOP);
		y += labelHeight + gap + 100;
		
		controlsLabel = createInfoLabel(getControlsTitleText(), "", y);
		controlsLabel.setFont(new Font(FONT_NAME, Font.BOLD, 14));
		y += labelHeight;
		
		JLabel[] controlLabels = createControlLabels();
		for (JLabel label : controlLabels) {
			label.setBounds(20, y, 140, 25);
			label.setForeground(new Color(100, 100, 120));
			infoPanel.add(label);
			y += 25;
		}
		
		infoPanel.add(scoreLabel);
		infoPanel.add(levelLabel);
		infoPanel.add(linesLabel);
		infoPanel.add(timeLabel);
		infoPanel.add(nextPieceLabel);
		infoPanel.add(controlsLabel);
	}
	
	private JLabel createInfoLabel(String text, String value, int y) {
		JLabel label = new JLabel("<html>" + text + "<br><font size='+1' color='#505070'>" + value + "</font></html>");
		label.setBounds(20, y, 140, 50);
		label.setForeground(LABEL_COLOR);
		label.setFont(new Font(FONT_NAME, Font.BOLD, 14));
		label.setVerticalAlignment(SwingConstants.CENTER);
		return label;
	}
	
	private JLabel[] createControlLabels() {
		if (config.getLanguage() == GameConfig.LANGUAGE_CHINESE) {
			return new JLabel[] {
				new JLabel("← → 左右移动"),
				new JLabel("↓ 下移"),
				new JLabel("A 逆时针旋转"),
				new JLabel("D 顺时针旋转"),
				new JLabel("空格 硬降"),
				new JLabel("P 暂停")
			};
		} else {
			return new JLabel[] {
				new JLabel("← → Move Left/Right"),
				new JLabel("↓ Move Down"),
				new JLabel("A Rotate CCW"),
				new JLabel("D Rotate CW"),
				new JLabel("Space Hard Drop"),
				new JLabel("P Pause")
			};
		}
	}
	
	private void setupLayout() {
		JPanel gameArea = new JPanel() {
			private static final long serialVersionUID = 1L;
			
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				paintGameArea(g);
			}
		};
		gameArea.setBackground(BACKGROUND_COLOR);
		gameArea.setPreferredSize(new Dimension(
			COLUMNS * Cell.CELL_SIZE + 20,
			ROWS * Cell.CELL_SIZE + 20
		));
		
		add(gameArea, BorderLayout.CENTER);
		add(infoPanel, BorderLayout.EAST);
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		paintGameArea(g);
	}
	
	private void paintGameArea(Graphics g) {
		Graphics2D g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		int cellSize = Cell.CELL_SIZE;
		int offsetX = 10;
		int offsetY = 10;
		
		g2d.setColor(new Color(200, 210, 230));
		g2d.fillRect(offsetX - 2, offsetY - 2, COLUMNS * cellSize + 4, ROWS * cellSize + 4);
		
		g2d.setColor(GRID_COLOR);
		for (int i = 0; i < ROWS; i++) {
			for (int j = 0; j < COLUMNS; j++) {
				g2d.fillRect(
					offsetX + j * cellSize + 1,
					offsetY + i * cellSize + 1,
					cellSize - 2,
					cellSize - 2
				);
			}
		}
		
		g2d.setColor(new Color(220, 230, 245));
		for (int i = 0; i <= ROWS; i++) {
			g2d.drawLine(
				offsetX,
				offsetY + i * cellSize,
				offsetX + COLUMNS * cellSize,
				offsetY + i * cellSize
			);
		}
		for (int j = 0; j <= COLUMNS; j++) {
			g2d.drawLine(
				offsetX + j * cellSize,
				offsetY,
				offsetX + j * cellSize,
				offsetY + ROWS * cellSize
			);
		}
		
		for (int i = 0; i < ROWS; i++) {
			for (int j = 0; j < COLUMNS; j++) {
				if (wall[i][j] != null) {
					paintCell(g2d, wall[i][j], offsetX, offsetY);
				}
			}
		}
		
		if (currentTetromino != null) {
			for (Cell cell : getCurrentCells()) {
				paintCell(g2d, cell, offsetX, offsetY);
			}
			
			paintGhostPiece(g2d, offsetX, offsetY);
		}
		
		if (state.isPaused()) {
			g2d.setColor(new Color(200, 200, 220, 180));
			g2d.fillRect(offsetX, offsetY, COLUMNS * cellSize, ROWS * cellSize);
			
			g2d.setColor(new Color(60, 80, 150));
			g2d.setFont(new Font(FONT_NAME, Font.BOLD, 36));
			String pauseText = config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "暂停" : "PAUSED";
			int textWidth = g2d.getFontMetrics().stringWidth(pauseText);
			g2d.drawString(
				pauseText,
				offsetX + (COLUMNS * cellSize - textWidth) / 2,
				offsetY + ROWS * cellSize / 2
			);
		}
	}
	
	private void paintCell(Graphics2D g2d, Cell cell, int offsetX, int offsetY) {
		int cellSize = Cell.CELL_SIZE;
		int x = offsetX + cell.getX() * cellSize;
		int y = offsetY + cell.getY() * cellSize;
		
		Color baseColor = getCellColor(cell);
		
		GradientPaint gradient = new GradientPaint(
			x, y, baseColor.brighter(),
			x + cellSize, y + cellSize, baseColor.darker()
		);
		g2d.setPaint(gradient);
		g2d.fillRect(x + 2, y + 2, cellSize - 4, cellSize - 4);
		
		g2d.setColor(baseColor.brighter());
		g2d.fillRect(x + 2, y + 2, cellSize - 4, 3);
		g2d.fillRect(x + 2, y + 2, 3, cellSize - 4);
		
		g2d.setColor(baseColor.darker().darker());
		g2d.fillRect(x + 2, y + cellSize - 5, cellSize - 4, 3);
		g2d.fillRect(x + cellSize - 5, y + 2, 3, cellSize - 4);
	}
	
	private void paintGhostPiece(Graphics2D g2d, int offsetX, int offsetY) {
		if (currentTetromino == null) return;
		
		int cellSize = Cell.CELL_SIZE;
		Cell[] ghostCells = calculateGhostPosition();
		
		for (Cell cell : ghostCells) {
			int x = offsetX + cell.getX() * cellSize;
			int y = offsetY + cell.getY() * cellSize;
			
			Color baseColor = getCellColor(cell);
			g2d.setColor(new Color(
				baseColor.getRed() / 2,
				baseColor.getGreen() / 2,
				baseColor.getBlue() / 2,
				100
			));
			
			g2d.drawRect(x + 2, y + 2, cellSize - 4, cellSize - 4);
		}
	}
	
	private Cell[] calculateGhostPosition() {
		if (currentTetromino == null) return new Cell[0];
		
		Cell[] cells = getCurrentCells();
		Cell[] ghostCells = new Cell[cells.length];
		
		for (int i = 0; i < cells.length; i++) {
			ghostCells[i] = new Cell(cells[i].getX(), cells[i].getY(), getCellColorIndex(cells[i]));
		}
		
		while (!isGhostReachBottom(ghostCells)) {
			for (Cell cell : ghostCells) {
				cell.setY(cell.getY() + 1);
			}
		}
		
		return ghostCells;
	}
	
	private boolean isGhostReachBottom(Cell[] cells) {
		for (Cell cell : cells) {
			int y = cell.getY() + 1;
			if (y >= ROWS || (y >= 0 && cell.getX() >= 0 && cell.getX() < COLUMNS && wall[y][cell.getX()] != null)) {
				return true;
			}
		}
		return false;
	}
	
	private Color getCellColor(Cell cell) {
		switch (cell.getColor()) {
			case Cell.COLOR_CYAN: return Color.CYAN;
			case Cell.COLOR_BLUE: return Color.BLUE;
			case Cell.COLOR_GREEN: return Color.GREEN;
			case Cell.COLOR_YELLOW: return Color.YELLOW;
			case Cell.COLOR_ORANGE: return Color.ORANGE;
			case Cell.COLOR_RED: return Color.RED;
			case Cell.COLOR_PINK: return Color.PINK;
			default: return Color.GRAY;
		}
	}
	
	private int getCellColorIndex(Cell cell) {
		switch (cell.getColor()) {
			case Cell.COLOR_CYAN: return 0;
			case Cell.COLOR_BLUE: return 1;
			case Cell.COLOR_GREEN: return 2;
			case Cell.COLOR_YELLOW: return 3;
			case Cell.COLOR_ORANGE: return 4;
			case Cell.COLOR_RED: return 5;
			case Cell.COLOR_PINK: return 6;
			default: return 0;
		}
	}
	
	public void resetGame() {
		randomNum = 0;
		random = new Random();
		wall = new Cell[ROWS][COLUMNS];
		
		if (autoDrop != null) {
			autoDrop.cancel();
		}
		autoDrop = new Timer();
		
		if (updateTimer != null) {
			updateTimer.cancel();
		}
		
		randomOne();
		
		updateTimer = new Timer();
		updateTimer.scheduleAtFixedRate(new TimerTask() {
			@Override
			public void run() {
				updateUI();
			}
		}, 0, 1000);
		
		autoDrop.schedule(new DropExecution(), (long) interval(), (long) interval());
		
		updateInfoLabels();
		requestFocusInWindow();
	}
	
	private void updateInfoLabels() {
		if (scoreLabel != null) {
			scoreLabel.setText("<html>" + getScoreText() + "<br><font size='+1' color='#505070'>" + state.getScore() + "</font></html>");
		}
		if (levelLabel != null) {
			levelLabel.setText("<html>" + getLevelText() + "<br><font size='+1' color='#505070'>" + state.getLevel() + "</font></html>");
		}
		if (linesLabel != null) {
			linesLabel.setText("<html>" + getLinesText() + "<br><font size='+1' color='#505070'>" + state.getLines() + "</font></html>");
		}
		if (timeLabel != null) {
			timeLabel.setText("<html>" + getTimeText() + "<br><font size='+1' color='#505070'>" + state.getFormattedTime() + "</font></html>");
		}
	}
	
	@Override
	public void updateUI() {
		super.updateUI();
		updateInfoLabels();
		repaint();
	}
	
	public void randomOne() {
		Tetromino tetromino = null;
		
		switch (random.nextInt(KIND)) {
			case I_SHAPED: 
				tetromino = new IShaped();
				break;
			case S_SHAPED: 
				tetromino = new SShaped();
				break;
			case T_SHAPED: 
				tetromino = new TShaped();
				break;
			case Z_SHAPED: 
				tetromino = new ZShaped();
				break;
			case L_SHAPED: 
				tetromino = new LShaped();
				break;
			case O_SHAPED: 
				tetromino = new OShaped();
				break;
			case J_SHAPED: 
				tetromino = new JShaped();
				break;
		}
		currentTetromino = tetromino;
		randomNum++;
	}
	
	public boolean isGameOver() {
		int x, y;
		for (int i = 0; i < getCurrentCells().length; i++) {
			x = getCurrentCells()[i].getX();
			y = getCurrentCells()[i].getY();
			
			if (isContain(x, y)) {
				return true;
			}
		}
		return false;
	}
	
	public double interval() {
		int level = state.getLevel();
		int difficultyMultiplier = config.getSpeedMultiplier();
		return INIT_SPEED * Math.pow((double) 39 / 38, 0 - (randomNum + level * 5)) * (1 + difficultyMultiplier * 0.5);
	}
	
	public KeyControl getInnerInstanceOfKeyControl() {
		return keyListener;
	}
	
	private class DropExecution extends TimerTask {	
		@Override
		public void run() {
			if (state.isPaused()) {
				return;
			}
			
			if (isGameOver()) {
				autoDrop.cancel();
				if (updateTimer != null) {
					updateTimer.cancel();
				}
				gameManager.showGameOver();
				return;
			}
			
			if (!isReachBottomEdge()) {
				currentTetromino.softDrop();
			} else {
				landIntoWall();
				removeRows();
				randomOne();
				
				autoDrop.cancel();
				autoDrop = new Timer();
				autoDrop.schedule(new DropExecution(), (long) interval(), (long) interval());
			}
			
			repaint();
		}	
	}
	
	public void landIntoWall() {
		int x, y;
		
		for (int i = 0; i < getCurrentCells().length; i++) {
			x = getCurrentCells()[i].getX();
			y = getCurrentCells()[i].getY();
			
			wall[y][x] = getCurrentCells()[i];
		}
	}
	
	private class KeyControl extends KeyAdapter {
		@Override
		public void keyPressed(KeyEvent e) {
			if (state.isPaused() && e.getKeyCode() != KeyEvent.VK_P) {
				return;
			}
			
			switch (e.getKeyCode()) {
				case KeyEvent.VK_LEFT:
					if (!isReachLeftEdge()) {
						currentTetromino.moveLeft();
						repaint();
					}					
					break;
					
				case KeyEvent.VK_RIGHT:
					if (!isReachRightEdge()) {
						currentTetromino.moveRight();
						repaint();
					}
					break;
				
				case KeyEvent.VK_DOWN:
					if (!isReachBottomEdge()) {
						currentTetromino.softDrop();
						repaint();
					}
					break;
					
				case KeyEvent.VK_SPACE:
					hardDrop();
					landIntoWall();
					removeRows();
					
					randomOne();
					autoDrop.cancel();
					autoDrop = new Timer();
					autoDrop.schedule(new DropExecution(), (long) interval(), (long) interval());
					
					repaint();
					break;
					
				case KeyEvent.VK_D:
					if (!clockwiseRotateIsOutOfBounds() && !(currentTetromino instanceof OShaped)) {
						currentTetromino.clockwiseRotate(getAxis(), getRotateCells());
						repaint();
					}
					break;
					
				case KeyEvent.VK_A:
					if (!anticlockwiseRotateIsOutOfBounds() && !(currentTetromino instanceof OShaped)) {
						currentTetromino.anticlockwiseRotate(getAxis(), getRotateCells());
						repaint();
					}
					break;
					
				case KeyEvent.VK_P:
					togglePause();
					break;
			}
		}
	}
	
	private void togglePause() {
		if (state.isPaused()) {
			state.resumeGame();
		} else {
			state.pauseGame();
		}
		repaint();
	}
	
	private class IShaped extends Tetromino {
		public IShaped() {
			cells = new Cell[4];
			
			cells[1] = new Cell(3, 0, Cell.COLOR_CYAN);
			cells[0] = new Cell(4, 0, Cell.COLOR_CYAN);
			cells[2] = new Cell(5, 0, Cell.COLOR_CYAN);
			cells[3] = new Cell(6, 0, Cell.COLOR_CYAN);
			
			setAxis();
			setRotateCells();
			
			repaint();
		}
	}
	
	private class SShaped extends Tetromino {
		public SShaped() {
			cells = new Cell[4];
			
			cells[0] = new Cell(4, 0, Cell.COLOR_BLUE);
			cells[1] = new Cell(5, 0, Cell.COLOR_BLUE);
			cells[2] = new Cell(3, 1, Cell.COLOR_BLUE);
			cells[3] = new Cell(4, 1, Cell.COLOR_BLUE);
			
			setAxis();
			setRotateCells();
			
			repaint();
		}
	}
	
	private class TShaped extends Tetromino {
		public TShaped() {
			cells = new Cell[4];
			
			cells[1] = new Cell(3, 0, Cell.COLOR_GREEN);
			cells[0] = new Cell(4, 0, Cell.COLOR_GREEN);
			cells[2] = new Cell(5, 0, Cell.COLOR_GREEN);
			cells[3] = new Cell(4, 1, Cell.COLOR_GREEN);
			
			setAxis();
			setRotateCells();
			
			repaint();
		}
	}
	
	private class ZShaped extends Tetromino {
		public ZShaped() {
			cells = new Cell[4];
			
			cells[1] = new Cell(3, 0, Cell.COLOR_ORANGE);
			cells[2] = new Cell(4, 0, Cell.COLOR_ORANGE);
			cells[0] = new Cell(4, 1, Cell.COLOR_ORANGE);
			cells[3] = new Cell(5, 1, Cell.COLOR_ORANGE);
			
			setAxis();
			setRotateCells();
			
			repaint();
		}
	}
	
	private class LShaped extends Tetromino {
		public LShaped() {
			cells = new Cell[4];
			
			cells[1] = new Cell(3, 0, Cell.COLOR_PINK);
			cells[0] = new Cell(4, 0, Cell.COLOR_PINK);
			cells[2] = new Cell(5, 0, Cell.COLOR_PINK);
			cells[3] = new Cell(3, 1, Cell.COLOR_PINK);
			
			setAxis();
			setRotateCells();
			
			repaint();
		}
	}
	
	private class OShaped extends Tetromino {
		public OShaped() {
			cells = new Cell[4];
			
			cells[0] = new Cell(4, 0, Cell.COLOR_RED);
			cells[1] = new Cell(5, 0, Cell.COLOR_RED);
			cells[2] = new Cell(4, 1, Cell.COLOR_RED);
			cells[3] = new Cell(5, 1, Cell.COLOR_RED);
			
			setAxis();
			setRotateCells();
			
			repaint();
		}
	}
	
	private class JShaped extends Tetromino {
		public JShaped() {
			cells = new Cell[4];
			
			cells[1] = new Cell(3, 0, Cell.COLOR_YELLOW);
			cells[0] = new Cell(4, 0, Cell.COLOR_YELLOW);
			cells[2] = new Cell(5, 0, Cell.COLOR_YELLOW);
			cells[3] = new Cell(5, 1, Cell.COLOR_YELLOW);
			
			setAxis();
			setRotateCells();
			
			repaint();
		}
	}
	
	public void removeRows() {
		int removedCount = 0;
		for (int i = 0; i < ROWS; i++) {
			if (removeSingleRow(i)) {
				removedCount++;
				i--;
			}
		}
		
		if (removedCount > 0) {
			state.addLines(removedCount);
			updateInfoLabels();
		}
	}
	
	private boolean removeSingleRow(int rowIndex) {
		for (int j = 0; j < COLUMNS; j++) {
			if (wall[rowIndex][j] == null) {
				return false;
			}
		}
		
		for (int k = rowIndex; k >= 1; k--) {
			System.arraycopy(wall[k - 1], 0, wall[k], 0, COLUMNS);
			
			for (int m = 0; m < COLUMNS; m++) {
				if (wall[k][m] != null) {
					wall[k][m].setY(wall[k][m].getY() + 1);
				}
			}
		}
		Arrays.fill(wall[0], null);
		return true;
	}
	
	public Cell getAxis() {
		return currentTetromino.getAxis();
	}
	
	public Cell[] getRotateCells() {
		return currentTetromino.getRotateCells();
	}
	
	public Cell[] getCurrentCells() {
		return currentTetromino.getCells();
	}
	
	public boolean isReachBottomEdge() {
		int oldY, newY, oldX;
		
		for (int i = 0; i < getCurrentCells().length; i++) {
			oldY = getCurrentCells()[i].getY();
			newY = oldY + 1;
			oldX = getCurrentCells()[i].getX();
			
			if (oldY == ROWS - 1) {
				return true;
			}
			
			if (isContain(oldX, newY)) {
				return true;
			}
		}
		return false;
	}
	
	public boolean isReachLeftEdge() {
		int oldX, newX, oldY;
		
		for (int i = 0; i < getCurrentCells().length; i++) {
			oldX = getCurrentCells()[i].getX();
			newX = oldX - 1;
			oldY = getCurrentCells()[i].getY();
			
			if (oldX == 0 || isContain(newX, oldY)) {
				return true;
			}
		}
		return false;
	}
	
	public boolean isReachRightEdge() {
		int oldX, newX, oldY;
		
		for (int i = 0; i < getCurrentCells().length; i++) {
			oldX = getCurrentCells()[i].getX();
			newX = oldX + 1;
			oldY = getCurrentCells()[i].getY();
			
			if (oldX == COLUMNS - 1 || isContain(newX, oldY)) {
				return true;
			}
		}
		return false;
	}
	
	public boolean clockwiseRotateIsOutOfBounds() {
		int oldX;
		int oldY;
		int newX;
		int newY;
		
		for (int i = 0; i < 3; i++) {
			oldX = getRotateCells()[i].getX();
			oldY = getRotateCells()[i].getY();
			
			newX = getAxis().getX() - oldY + getAxis().getY();
			newY = getAxis().getY() + oldX - getAxis().getX();
			
			if (newX < 0 || newY < 0 || newX > COLUMNS - 1 || newY > ROWS - 1) {
				return true;
			}
			
			if (isContain(newX, newY)) {
				return true;
			}
		}
		
		return false;
	}
	
	public boolean anticlockwiseRotateIsOutOfBounds() {
		int oldX;
		int oldY;
		int newX;
		int newY;
		
		for (int i = 0; i < 3; i++) {
			oldX = getRotateCells()[i].getX();
			oldY = getRotateCells()[i].getY();
			
			newX = getAxis().getX() - getAxis().getY() + oldY;
			newY = getAxis().getY() + getAxis().getX() - oldX;
			
			if (newX < 0 || newY < 0 || newX > COLUMNS - 1 || newY > ROWS - 1) {
				return true;
			}
			
			if (isContain(newX, newY)) {
				return true;
			}
		}
		
		return false;
	}
	
	public boolean isContain(int x, int y) {
		if (y < 0 || y >= ROWS || x < 0 || x >= COLUMNS) {
			return false;
		}
		return wall[y][x] != null;
	}
	
	public void hardDrop() {
		while (!isReachBottomEdge()) {
			currentTetromino.softDrop();
		}
	}
	
	private String getScoreText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "分数" : "Score";
	}
	
	private String getLevelText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "等级" : "Level";
	}
	
	private String getLinesText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "消除行数" : "Lines";
	}
	
	private String getTimeText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "时间" : "Time";
	}
	
	private String getNextText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "下一个" : "Next";
	}
	
	private String getControlsTitleText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "操作说明" : "Controls";
	}
}