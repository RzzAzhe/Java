package mines;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Main game frame
 * @author Leslie Leung
 */
public class MinesFrame extends JFrame{
	
	private MinesFields ms;
	private JButton btnRestart;
	private JButton btnBack;
	private int rows;
	private int columns;
	private int minesNum;
	
	/**
	 * MinesFrame constructor
	 * @param rows number of rows
	 * @param columns number of columns
	 * @param minesNum number of mines
	 */
	public MinesFrame(int rows, int columns, int minesNum){
		this.rows = rows;
		this.columns = columns;
		this.minesNum = minesNum;
		
		int width = columns * Field.FIELD_SIZE + 50;
		int height = rows * Field.FIELD_SIZE + 100;
		
		// Ensure window size fits screen
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		if(width > screenSize.width - 100) {
			width = screenSize.width - 100;
		}
		if(height > screenSize.height - 100) {
			height = screenSize.height - 100;
		}
		
		setSize(width, height);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setTitle("Minesweeper - " + rows + "x" + columns);
		setResizable(true);
		
		JPanel topPanel = new JPanel(new FlowLayout());
		
		btnRestart = new JButton("Restart");
		btnRestart.addActionListener(new Restart());
		
		btnBack = new JButton("Back to Menu");
		btnBack.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();
				new StartFrame();
			}
		});
		
		topPanel.add(btnRestart);
		topPanel.add(btnBack);
		
		add(topPanel, BorderLayout.NORTH);

		ms = new MinesFields(rows, columns, minesNum);
		add(ms, BorderLayout.CENTER);

		// Register mouse listeners
		addMouseListener(ms.getInnerInstance());
		ms.addMouseListener(ms.getInnerInstance());

		setVisible(true);
	}
	
	/**
	 * Inner class for restart button action
	 * @author Leslie Leung
	 */
	private class Restart implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			remove(ms);
			ms = new MinesFields(rows, columns, minesNum);
			add(ms, BorderLayout.CENTER);

			// Register mouse listeners
			addMouseListener(ms.getInnerInstance());
			ms.addMouseListener(ms.getInnerInstance());

			revalidate();
			repaint();
		}
	}

	public static void main(String[] args) {
		new StartFrame();
	}
}
