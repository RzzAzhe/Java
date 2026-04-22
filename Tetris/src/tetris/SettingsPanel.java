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
import java.util.Hashtable;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class SettingsPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	
	private GameManager gameManager;
	private GameConfig config;
	
	private JLabel titleLabel;
	private JLabel difficultyLabel;
	private JComboBox<String> difficultyCombo;
	private JLabel resolutionLabel;
	private JComboBox<String> resolutionCombo;
	private JLabel languageLabel;
	private JComboBox<String> languageCombo;
	private JButton backButton;
	private JButton applyButton;
	
	private static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
	private static final Color TITLE_COLOR = new Color(100, 120, 255);
	private static final Color LABEL_COLOR = new Color(80, 80, 100);
	private static final Color BUTTON_COLOR = new Color(70, 130, 255);
	private static final Color BUTTON_HOVER_COLOR = new Color(100, 160, 255);
	private static final Color PANEL_COLOR = new Color(235, 238, 245);
	
	private static final String FONT_NAME = "Microsoft YaHei";
	
	private int tempDifficulty;
	private int tempResolution;
	private int tempLanguage;
	
	public SettingsPanel() {
		gameManager = GameManager.getInstance();
		config = gameManager.getConfig();
		
		tempDifficulty = config.getDifficulty();
		tempResolution = config.getResolution();
		tempLanguage = config.getLanguage();
		
		setBackground(BACKGROUND_COLOR);
		setLayout(new BorderLayout());
		
		initComponents();
		setupLayout();
	}
	
	private void initComponents() {
		titleLabel = new JLabel(getSettingsTitleText());
		titleLabel.setFont(new Font(FONT_NAME, Font.BOLD, 36));
		titleLabel.setForeground(TITLE_COLOR);
		titleLabel.setHorizontalAlignment(JLabel.CENTER);
		
		difficultyLabel = new JLabel(getDifficultyText() + ":");
		difficultyLabel.setFont(new Font(FONT_NAME, Font.PLAIN, 16));
		difficultyLabel.setForeground(LABEL_COLOR);
		
		String[] difficultyOptions = getDifficultyOptions();
		difficultyCombo = new JComboBox<>(difficultyOptions);
		difficultyCombo.setSelectedIndex(tempDifficulty);
		difficultyCombo.setFont(new Font(FONT_NAME, Font.PLAIN, 14));
		difficultyCombo.setPreferredSize(new Dimension(150, 30));
		difficultyCombo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				tempDifficulty = difficultyCombo.getSelectedIndex();
			}
		});
		
		resolutionLabel = new JLabel(getResolutionText() + ":");
		resolutionLabel.setFont(new Font(FONT_NAME, Font.PLAIN, 16));
		resolutionLabel.setForeground(LABEL_COLOR);
		
		String[] resolutionOptions = getResolutionOptions();
		resolutionCombo = new JComboBox<>(resolutionOptions);
		resolutionCombo.setSelectedIndex(tempResolution);
		resolutionCombo.setFont(new Font(FONT_NAME, Font.PLAIN, 14));
		resolutionCombo.setPreferredSize(new Dimension(150, 30));
		resolutionCombo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				tempResolution = resolutionCombo.getSelectedIndex();
			}
		});
		
		languageLabel = new JLabel(getLanguageText() + ":");
		languageLabel.setFont(new Font(FONT_NAME, Font.PLAIN, 16));
		languageLabel.setForeground(LABEL_COLOR);
		
		String[] languageOptions = getLanguageOptions();
		languageCombo = new JComboBox<>(languageOptions);
		languageCombo.setSelectedIndex(tempLanguage);
		languageCombo.setFont(new Font(FONT_NAME, Font.PLAIN, 14));
		languageCombo.setPreferredSize(new Dimension(150, 30));
		languageCombo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				tempLanguage = languageCombo.getSelectedIndex();
				updateLanguageTexts();
			}
		});
		
		backButton = createStyledButton(getBackText());
		backButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				gameManager.showMenu();
			}
		});
		
		applyButton = createStyledButton(getApplyText());
		applyButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				applySettings();
				gameManager.showMenu();
			}
		});
	}
	
	private void setupLayout() {
		JPanel titlePanel = new JPanel();
		titlePanel.setBackground(BACKGROUND_COLOR);
		titlePanel.add(titleLabel);
		add(titlePanel, BorderLayout.NORTH);
		
		JPanel settingsPanel = new JPanel();
		settingsPanel.setBackground(PANEL_COLOR);
		settingsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		settingsPanel.setLayout(new GridBagLayout());
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(15, 15, 15, 15);
		gbc.anchor = GridBagConstraints.WEST;
		
		gbc.gridx = 0;
		gbc.gridy = 0;
		settingsPanel.add(difficultyLabel, gbc);
		
		gbc.gridx = 1;
		settingsPanel.add(difficultyCombo, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 1;
		settingsPanel.add(resolutionLabel, gbc);
		
		gbc.gridx = 1;
		settingsPanel.add(resolutionCombo, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 2;
		settingsPanel.add(languageLabel, gbc);
		
		gbc.gridx = 1;
		settingsPanel.add(languageCombo, gbc);
		
		JPanel centerPanel = new JPanel();
		centerPanel.setBackground(BACKGROUND_COLOR);
		centerPanel.add(settingsPanel);
		add(centerPanel, BorderLayout.CENTER);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(BACKGROUND_COLOR);
		buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		buttonPanel.add(backButton);
		buttonPanel.add(applyButton);
		
		add(buttonPanel, BorderLayout.SOUTH);
	}
	
	private JButton createStyledButton(String text) {
		JButton button = new JButton(text);
		button.setFont(new Font(FONT_NAME, Font.BOLD, 16));
		button.setForeground(Color.WHITE);
		button.setBackground(BUTTON_COLOR);
		button.setFocusPainted(false);
		button.setBorderPainted(false);
		button.setOpaque(true);
		button.setPreferredSize(new Dimension(120, 40));
		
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
	
	private void applySettings() {
		config.setDifficulty(tempDifficulty);
		config.setResolution(tempResolution);
		config.setLanguage(tempLanguage);
		
		javax.swing.JFrame frame = gameManager.getMainFrame();
		if (frame != null && frame instanceof TetrisFrame) {
			((TetrisFrame) frame).updateWindowSize();
		}
	}
	
	private void updateLanguageTexts() {
		titleLabel.setText(getSettingsTitleText());
		difficultyLabel.setText(getDifficultyText() + ":");
		resolutionLabel.setText(getResolutionText() + ":");
		languageLabel.setText(getLanguageText() + ":");
		backButton.setText(getBackText());
		applyButton.setText(getApplyText());
		
		updateComboBoxModels();
	}
	
	private void updateComboBoxModels() {
		String[] difficultyOptions = getDifficultyOptions();
		int selectedDifficulty = difficultyCombo.getSelectedIndex();
		difficultyCombo.setModel(new javax.swing.DefaultComboBoxModel<>(difficultyOptions));
		difficultyCombo.setSelectedIndex(selectedDifficulty);
		
		String[] resolutionOptions = getResolutionOptions();
		int selectedResolution = resolutionCombo.getSelectedIndex();
		resolutionCombo.setModel(new javax.swing.DefaultComboBoxModel<>(resolutionOptions));
		resolutionCombo.setSelectedIndex(selectedResolution);
		
		String[] languageOptions = getLanguageOptions();
		int selectedLanguage = languageCombo.getSelectedIndex();
		languageCombo.setModel(new javax.swing.DefaultComboBoxModel<>(languageOptions));
		languageCombo.setSelectedIndex(selectedLanguage);
	}
	
	private String getSettingsTitleText() {
		return tempLanguage == GameConfig.LANGUAGE_CHINESE ? "设置" : "Settings";
	}
	
	private String getDifficultyText() {
		return tempLanguage == GameConfig.LANGUAGE_CHINESE ? "难度" : "Difficulty";
	}
	
	private String getResolutionText() {
		return tempLanguage == GameConfig.LANGUAGE_CHINESE ? "分辨率" : "Resolution";
	}
	
	private String getLanguageText() {
		return tempLanguage == GameConfig.LANGUAGE_CHINESE ? "语言" : "Language";
	}
	
	private String getBackText() {
		return tempLanguage == GameConfig.LANGUAGE_CHINESE ? "返回" : "Back";
	}
	
	private String getApplyText() {
		return tempLanguage == GameConfig.LANGUAGE_CHINESE ? "应用" : "Apply";
	}
	
	private String[] getDifficultyOptions() {
		if (tempLanguage == GameConfig.LANGUAGE_CHINESE) {
			return new String[]{"简单", "中等", "困难"};
		} else {
			return new String[]{"Easy", "Medium", "Hard"};
		}
	}
	
	private String[] getResolutionOptions() {
		if (tempLanguage == GameConfig.LANGUAGE_CHINESE) {
			return new String[]{"小", "中", "大"};
		} else {
			return new String[]{"Small", "Medium", "Large"};
		}
	}
	
	private String[] getLanguageOptions() {
		return new String[]{"中文", "English"};
	}
}