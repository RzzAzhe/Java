package mines;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Game start menu frame
 * @author Leslie Leung
 */
public class StartFrame extends JFrame {
	
	// Easy difficulty: 16x16 with 30 mines
	private static final int EASY_ROWS = 16;
	private static final int EASY_COLUMNS = 16;
	private static final int EASY_MINES = 30;
	
	// Medium difficulty: 20x20 with 60 mines
	private static final int MEDIUM_ROWS = 20;
	private static final int MEDIUM_COLUMNS = 20;
	private static final int MEDIUM_MINES = 60;
	
	// Hard difficulty: 25x25 with 100 mines
	private static final int HARD_ROWS = 25;
	private static final int HARD_COLUMNS = 25;
	private static final int HARD_MINES = 100;
	
	/**
	 * StartFrame constructor
	 */
	public StartFrame() {
		setTitle("Minesweeper");
		setSize(400, 350);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);
		
		JPanel mainPanel = new JPanel(new BorderLayout());
		
		// Title label
		JLabel titleLabel = new JLabel("Minesweeper", JLabel.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
		titleLabel.setBorder(new javax.swing.border.EmptyBorder(40, 0, 20, 0));
		mainPanel.add(titleLabel, BorderLayout.NORTH);
		
		// Difficulty buttons panel
		JPanel buttonPanel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridwidth = GridBagConstraints.REMAINDER;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.insets = new Insets(10, 80, 10, 80);
		
		// Easy button
		JButton btnEasy = new JButton("Easy (16x16)");
		btnEasy.setFont(new Font("Arial", Font.PLAIN, 16));
		btnEasy.setPreferredSize(new Dimension(200, 45));
		btnEasy.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				startGame(EASY_ROWS, EASY_COLUMNS, EASY_MINES);
			}
		});
		buttonPanel.add(btnEasy, gbc);
		
		// Medium button
		JButton btnMedium = new JButton("Medium (20x20)");
		btnMedium.setFont(new Font("Arial", Font.PLAIN, 16));
		btnMedium.setPreferredSize(new Dimension(200, 45));
		btnMedium.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				startGame(MEDIUM_ROWS, MEDIUM_COLUMNS, MEDIUM_MINES);
			}
		});
		buttonPanel.add(btnMedium, gbc);
		
		// Hard button
		JButton btnHard = new JButton("Hard (25x25)");
		btnHard.setFont(new Font("Arial", Font.PLAIN, 16));
		btnHard.setPreferredSize(new Dimension(200, 45));
		btnHard.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				startGame(HARD_ROWS, HARD_COLUMNS, HARD_MINES);
			}
		});
		buttonPanel.add(btnHard, gbc);
		
		mainPanel.add(buttonPanel, BorderLayout.CENTER);
		
		add(mainPanel);
		setVisible(true);
	}
	
	/**
	 * Start the game with specified difficulty
	 * @param rows number of rows
	 * @param columns number of columns
	 * @param minesNum number of mines
	 */
	private void startGame(int rows, int columns, int minesNum) {
		dispose();
		new MinesFrame(rows, columns, minesNum);
	}
	
	public static void main(String[] args) {
		new StartFrame();
	}
}
