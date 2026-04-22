package tetris;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class GameOverPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	
	private GameManager gameManager;
	private GameConfig config;
	private GameState state;
	
	private JLabel titleLabel;
	private JLabel scoreLabel;
	private JLabel levelLabel;
	private JLabel linesLabel;
	private JLabel timeLabel;
	private JButton restartButton;
	private JButton menuButton;
	
	private static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
	private static final Color TITLE_COLOR = new Color(255, 100, 130);
	private static final Color LABEL_COLOR = new Color(80, 80, 100);
	private static final Color VALUE_COLOR = new Color(100, 120, 255);
	private static final Color BUTTON_COLOR = new Color(70, 130, 255);
	private static final Color BUTTON_HOVER_COLOR = new Color(100, 160, 255);
	private static final Color PANEL_COLOR = new Color(235, 238, 245);
	
	private static final String FONT_NAME = "Microsoft YaHei";
	
	public GameOverPanel() {
		gameManager = GameManager.getInstance();
		config = gameManager.getConfig();
		state = gameManager.getState();
		
		setBackground(BACKGROUND_COLOR);
		setLayout(new BorderLayout());
		
		initComponents();
		setupLayout();
	}
	
	private void initComponents() {
		titleLabel = new JLabel(getGameOverText());
		titleLabel.setFont(new Font(FONT_NAME, Font.BOLD, 48));
		titleLabel.setForeground(TITLE_COLOR);
		titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
		
		scoreLabel = new JLabel(getScoreText() + ": 0");
		scoreLabel.setFont(new Font(FONT_NAME, Font.PLAIN, 20));
		scoreLabel.setForeground(LABEL_COLOR);
		
		levelLabel = new JLabel(getLevelText() + ": 1");
		levelLabel.setFont(new Font(FONT_NAME, Font.PLAIN, 20));
		levelLabel.setForeground(LABEL_COLOR);
		
		linesLabel = new JLabel(getLinesText() + ": 0");
		linesLabel.setFont(new Font(FONT_NAME, Font.PLAIN, 20));
		linesLabel.setForeground(LABEL_COLOR);
		
		timeLabel = new JLabel(getTimeText() + ": 00:00");
		timeLabel.setFont(new Font(FONT_NAME, Font.PLAIN, 20));
		timeLabel.setForeground(LABEL_COLOR);
		
		restartButton = createStyledButton(getRestartText());
		restartButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				gameManager.startNewGame();
			}
		});
		
		menuButton = createStyledButton(getMenuText());
		menuButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				gameManager.showMenu();
			}
		});
	}
	
	private void setupLayout() {
		JPanel titlePanel = new JPanel();
		titlePanel.setBackground(BACKGROUND_COLOR);
		titlePanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
		titlePanel.add(titleLabel);
		add(titlePanel, BorderLayout.NORTH);
		
		JPanel statsPanel = new JPanel();
		statsPanel.setBackground(PANEL_COLOR);
		statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
		statsPanel.setLayout(new GridBagLayout());
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(15, 15, 15, 15);
		gbc.anchor = GridBagConstraints.WEST;
		gbc.gridx = 0;
		gbc.gridy = 0;
		
		statsPanel.add(scoreLabel, gbc);
		
		gbc.gridy = 1;
		statsPanel.add(levelLabel, gbc);
		
		gbc.gridy = 2;
		statsPanel.add(linesLabel, gbc);
		
		gbc.gridy = 3;
		statsPanel.add(timeLabel, gbc);
		
		JPanel centerPanel = new JPanel();
		centerPanel.setBackground(BACKGROUND_COLOR);
		centerPanel.add(statsPanel);
		add(centerPanel, BorderLayout.CENTER);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(BACKGROUND_COLOR);
		buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 40, 20));
		
		buttonPanel.add(restartButton);
		buttonPanel.add(menuButton);
		
		add(buttonPanel, BorderLayout.SOUTH);
	}
	
	private JButton createStyledButton(String text) {
		JButton button = new JButton(text);
		button.setFont(new Font(FONT_NAME, Font.BOLD, 18));
		button.setForeground(Color.WHITE);
		button.setBackground(BUTTON_COLOR);
		button.setFocusPainted(false);
		button.setBorderPainted(false);
		button.setOpaque(true);
		button.setPreferredSize(new Dimension(150, 50));
		
		button.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mouseEntered(java.awt.event.MouseEvent evt) {
				button.setBackground(BUTTON_HOVER_COLOR);
			}
			
			@Override
			public void mouseExited(java.awt.event.MouseEvent evt) {
				button.setBackground(BUTTON_COLOR);
			}
		});
		
		return button;
	}
	
	public void updateStats() {
		scoreLabel.setText(getScoreText() + ": " + state.getScore());
		levelLabel.setText(getLevelText() + ": " + state.getLevel());
		linesLabel.setText(getLinesText() + ": " + state.getLines());
		timeLabel.setText(getTimeText() + ": " + state.getFormattedTime());
	}
	
	@Override
	public void setVisible(boolean visible) {
		super.setVisible(visible);
		if (visible) {
			updateStats();
		}
	}
	
	private String getGameOverText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "游戏结束" : "Game Over";
	}
	
	private String getScoreText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "分数" : "Score";
	}
	
	private String getLevelText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "等级" : "Level";
	}
	
	private String getLinesText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "消除行数" : "Lines Cleared";
	}
	
	private String getTimeText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "游戏时间" : "Time";
	}
	
	private String getRestartText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "重新开始" : "Restart";
	}
	
	private String getMenuText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "返回主菜单" : "Main Menu";
	}
}