package tetris;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MenuPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	
	private GameManager gameManager;
	private GameConfig config;
	
	private JLabel titleLabel;
	private JButton startButton;
	private JButton settingsButton;
	private JButton exitButton;
	
	private static final Color BACKGROUND_COLOR = new Color(25, 25, 35);
	private static final Color TITLE_COLOR = new Color(255, 180, 100);
	private static final Color BUTTON_COLOR = new Color(60, 120, 100);
	private static final Color BUTTON_HOVER_COLOR = new Color(80, 150, 130);
	private static final Color BUTTON_TEXT_COLOR = new Color(240, 240, 240);
	
	private static final String FONT_NAME = "Microsoft YaHei";
	
	public MenuPanel() {
		gameManager = GameManager.getInstance();
		config = gameManager.getConfig();
		
		setBackground(BACKGROUND_COLOR);
		setLayout(new BorderLayout());
		
		initComponents();
		setupLayout();
	}
	
	private void initComponents() {
		titleLabel = new JLabel("TETRIS");
		titleLabel.setFont(new Font(FONT_NAME, Font.BOLD, 72));
		titleLabel.setForeground(TITLE_COLOR);
		titleLabel.setHorizontalAlignment(JLabel.CENTER);
		
		startButton = createStyledButton(getStartText());
		startButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				gameManager.startNewGame();
			}
		});
		
		settingsButton = createStyledButton(getSettingsText());
		settingsButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				gameManager.showSettings();
			}
		});
		
		exitButton = createStyledButton(getExitText());
		exitButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
	}
	
	private void setupLayout() {
		JPanel centerPanel = new JPanel();
		centerPanel.setBackground(BACKGROUND_COLOR);
		centerPanel.setLayout(new GridBagLayout());
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.insets = new Insets(20, 0, 40, 0);
		gbc.anchor = GridBagConstraints.CENTER;
		centerPanel.add(titleLabel, gbc);
		
		gbc.gridy = 1;
		gbc.insets = new Insets(10, 0, 10, 0);
		gbc.fill = GridBagConstraints.HORIZONTAL;
		centerPanel.add(startButton, gbc);
		
		gbc.gridy = 2;
		centerPanel.add(settingsButton, gbc);
		
		gbc.gridy = 3;
		centerPanel.add(exitButton, gbc);
		
		add(centerPanel, BorderLayout.CENTER);
		
		JPanel infoPanel = new JPanel();
		infoPanel.setBackground(BACKGROUND_COLOR);
		JLabel infoLabel = new JLabel(getControlsText());
		infoLabel.setForeground(Color.LIGHT_GRAY);
		infoLabel.setFont(new Font(FONT_NAME, Font.PLAIN, 12));
		infoPanel.add(infoLabel);
		add(infoPanel, BorderLayout.SOUTH);
	}
	
	private JButton createStyledButton(String text) {
		JButton button = new JButton(text);
		button.setFont(new Font(FONT_NAME, Font.BOLD, 18));
		button.setForeground(BUTTON_TEXT_COLOR);
		button.setBackground(BUTTON_COLOR);
		button.setFocusPainted(false);
		button.setBorderPainted(false);
		button.setOpaque(true);
		button.setPreferredSize(new Dimension(200, 50));
		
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
	
	private String getStartText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "开始游戏" : "Start Game";
	}
	
	private String getSettingsText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "设置" : "Settings";
	}
	
	private String getExitText() {
		return config.getLanguage() == GameConfig.LANGUAGE_CHINESE ? "退出" : "Exit";
	}
	
	private String getControlsText() {
		if (config.getLanguage() == GameConfig.LANGUAGE_CHINESE) {
			return "控制: 方向键移动 | A逆时针旋转 | D顺时针旋转 | 空格硬降";
		} else {
			return "Controls: Arrow keys move | A rotate CCW | D rotate CW | Space hard drop";
		}
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		g.setColor(new Color(80, 60, 40, 20));
		for (int i = 0; i < 25; i++) {
			int x = (int) (Math.random() * getWidth());
			int y = (int) (Math.random() * getHeight());
			int size = 15 + (int) (Math.random() * 35);
			g.fillRect(x, y, size, size);
		}
	}
}