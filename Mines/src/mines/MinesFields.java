package mines;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;
import javax.swing.*;

/**
 * Mine field panel
 * @author Leslie Leung
 */
public class MinesFields extends JPanel {
	private int rows;
	private int columns;
	private int minesNum;
	
	private Map<String, Field> fields;
	private List<Field> notMineFields;
	private GameRunScript mouseListener;
	
	/**
	 * MinesFields constructor
	 * @param rows number of rows
	 * @param columns number of columns
	 * @param minesNum number of mines
	 */
	public MinesFields(int rows, int columns, int minesNum) {
		this.rows = rows;
		this.columns = columns;
		this.minesNum = minesNum;
		
		setPreferredSize(new Dimension(columns * Field.FIELD_SIZE, rows * Field.FIELD_SIZE));
		
		fields = new HashMap<String, Field>();
		notMineFields = new ArrayList<Field>();
		mouseListener = new GameRunScript();
		Random random = new Random();
		
		int mineX, mineY;
		List<Field> aroundList;
		
		// Create all fields
		for(int x = 0; x < columns; x ++) {
			for(int y = 0; y < rows; y ++) {
				fields.put(x + "," + y, new Field(x, y));
			}
		}
		
		// Place mines randomly
		for(int i = 0; i < minesNum; i ++) {
			do {
				mineX = random.nextInt(columns);
				mineY = random.nextInt(rows);
			} while(isMine(mineX, mineY));
			
			setMine(mineX, mineY);
			aroundList = getAround(mineX, mineY);
			
			// Increment mine value for surrounding fields
			for(Field field: aroundList) {
				if(!field.isMine()) {
					field.setMineValue(field.getMineValue() + 1);
				}
			}
		}
		
		// Collect all non-mine fields
		for(int x = 0; x < columns; x ++) {
			for(int y = 0; y < rows; y ++) {
				if(!getField(x, y).isMine()) {
					notMineFields.add(getField(x, y));
				}
			}
		}
	}
	
	/**
	 * Get inner mouse listener instance
	 * @return inner instance
	 */
	public GameRunScript getInnerInstance() {
		return mouseListener;
	}
	
	/**
	 * Inner class for handling mouse events and game logic
	 * @author Leslie Leung
	 */
	 private class GameRunScript extends MouseAdapter {
		@Override
		public void mousePressed(MouseEvent e) {
			Point p = e.getPoint();
			int y = p.x / Field.FIELD_SIZE;
			int x = p.y / Field.FIELD_SIZE;

			// Left click - open field
			if(e.getButton() == MouseEvent.BUTTON1) {
				open(x, y);
			} 
			// Double click - open around
			if(e.getClickCount() == 2) {
				openAround(x, y);
			}
			// Right click - mark field
			if(e.getButton() == MouseEvent.BUTTON3) {
				mark(x, y);
			}
		} 
	}
	
	/**
	 * Check if all non-mine fields are opened
	 * @return true if all non-mine fields are opened, false otherwise
	 */
	public boolean isAllOpened() {
		for(Field field: notMineFields) {
			if(!field.isOpened()) {
				return false;
			}
		}
		explode();
		return true;
	}
	 
	/**
	 * Get a field by coordinates
	 * @param x row index
	 * @param y column index
	 * @return Field object
	 */
	public Field getField(int x, int y) {
		return fields.get(x + "," + y);
	}
	
	/**
	 * Get surrounding fields that are not mines
	 * @param x row index of center field
	 * @param y column index of center field
	 * @return list of surrounding non-mine fields
	 */
	public List<Field> getAround(int x, int y) { 
		List<Field> aroundList = new ArrayList<Field>();
		
		for(int m = -1; m <= 1; m ++) {
			for(int n = -1; n <= 1; n ++) {
				// Skip the center field
				if(m == 0 && n == 0) {
					continue;
				}
				
				// Check boundaries and add valid fields
				if(x + m < columns && x + m >= 0 && y + n >= 0 && y + n < rows) {
					aroundList.add(getField(x + m, y + n));
				}
			}
		}
		
		return aroundList;
	}
	
	/**
	 * Open a field with recursive flood fill when mineValue is 0
	 * @param x row index
	 * @param y column index
	 */
	public void open(int x, int y) {
		if(isCovered(x, y)) {
			// Hit a mine - game over
			if(isMine(x, y)) {
				explode();
				JOptionPane.showMessageDialog(null, "Game Over!");
				return;
			}			
			setOpened(x, y);
			repaint();
			
			if(isAllOpened()) {
				JOptionPane.showMessageDialog(null, "Congratulations! You Win!");
			}	
			
			// Recursively open surrounding fields if mineValue is 0
			if(getMineValue(x, y) == 0) {
				List<Field> aroundList = getAround(x, y);
				
				for(Field field: aroundList) {
					open(field.getX(), field.getY());
				}
			}
		}
	}
	
	/**
	 * Open surrounding fields when double-clicking on an opened field
	 * @param x row index
	 * @param y column index
	 */
	public void openAround(int x, int y) {
		if(isOpened(x, y) && getMineValue(x, y) > 0) {
			
			List<Field> aroundList = getAround(x, y);
			int mineNum = 0;
			
			for(Field field: aroundList) {
				// Count marked fields as mines
				if(field.isMarked()) {
					mineNum ++;
				}
			}
			
			// If marked count matches mine value, open remaining
			if(getMineValue(x, y) == mineNum) {
				for(Field field: aroundList) {	
					if(field.isMarked() && !field.isMine()) {
						// Wrong mark - game over
						explode();
						JOptionPane.showMessageDialog(null, "Game Over!");
					} else if(!field.isMarked() && !field.isMine()) {
						open(field.getX(), field.getY());
					}
				}
			}
		}
	}
	
	/**
	 * Set a field as opened
	 * @param x row index
	 * @param y column index
	 */
	public void setOpened(int x, int y) {
		getField(x, y).setStyle(Field.STYLE_OPENED);
	}
	
	/**
	 * Toggle mark on a field
	 * @param x row index
	 * @param y column index
	 */
	public void mark(int x, int y) {
		if(isCovered(x, y)) {
			setMarked(x, y);
			repaint();
		} else if(isMarked(x, y)) {
			setCovered(x, y);
			repaint();
		}
	}
	
	/**
	 * Set a field as marked
	 * @param x row index
	 * @param y column index
	 */
	public void setMarked(int x, int y) {
		getField(x, y).setStyle(Field.STYLE_MARKED);
	}
	
	/**
	 * Check if a field is marked
	 * @param x row index
	 * @param y column index
	 * @return true if marked, false otherwise
	 */
	public boolean isMarked(int x, int y) {
		return getField(x, y).isMarked();
	}
	
	/**
	 * Check if a field is a mine
	 * @param x row index
	 * @param y column index
	 * @return true if mine, false otherwise
	 */
	public boolean isMine(int x, int y) {
		return getField(x, y).isMine();
	}
		
	/**
	 * Set a field as a mine
	 * @param x row index
	 * @param y column index
	 */
	public void setMine(int x, int y) {
		getField(x, y).setMine();
	}
	
	/**
	 * Check if a field is opened
	 * @param x row index
	 * @param y column index
	 * @return true if opened, false otherwise
	 */
	public boolean isOpened(int x, int y) {
		return getField(x, y).isOpened();
	}
	
	/**
	 * Get the mine value of a field
	 * @param x row index
	 * @param y column index
	 * @return mine value
	 */
	public int getMineValue(int x, int y) {
		return getField(x, y).getMineValue();
	}
	
	/**
	 * Check if a field is covered
	 * @param x row index 
	 * @param y column index
	 * @return true if covered, false otherwise
	 */
	public boolean isCovered(int x, int y) {
		return getField(x, y).isCovered();
	}
	
	/**
	 * Set a field as covered
	 * @param x row index
	 * @param y column index
	 */
	public void setCovered(int x, int y) {
		getField(x, y).setStyle(Field.STYLE_COVERED);
	}
	
	/**
	 * Reveal all fields (game over)
	 */
	public void explode() {
		for(int x = 0; x < columns; x ++) {
			for(int y = 0; y < rows; y ++) {
				setOpened(x, y);
			}
		}
		repaint();
	}
	
	@Override
	public void paint(Graphics g) {
		g.setColor(Color.BLACK);
		g.fillRect(0, 0, getBounds().width, getBounds().height);
		
		for(int x = 0; x < columns; x ++) {
			for(int y = 0; y < rows; y ++) {
				getField(x, y).paintField(g);
			}
		}
	}
}
