package mines;

import java.awt.*;

/**
 * Grid cell class
 * @author Leslie Leung
 */
public class Field {
	public static final int STYLE_COVERED = 1;
	public static final int STYLE_OPENED = 2;
	public static final int STYLE_MARKED = 3;
	public static final int FIELD_SIZE = 25;

	private int mineValue;
	private int x;
	private int y;
	private int style;

	/**
	 * Field constructor
	 * @param x row index
	 * @param y column index
	 */
	public Field(int x, int y) {
		this.x = x;
		this.y = y;
		style = STYLE_COVERED;
		mineValue = 0;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public void setStyle(int style) {
		this.style = style;
	}

	/**
	 * Mark this field as a mine by setting mineValue to -100
	 */
	public void setMine() {
		mineValue = -100;
	}

	public int getMineValue() {
		return mineValue;
	}

	public void setMineValue(int value) {
		mineValue = value;
	}

	public boolean isMine() {
		return mineValue == -100;
	}

	public boolean isMarked() {
		return style == STYLE_MARKED;
	}

	public boolean isCovered() {
		return style == STYLE_COVERED;
	}

	public boolean isOpened() {
		return style == STYLE_OPENED;
	}

	/**
	 * Paint the field
	 * @param g Graphics context
	 */
	public void paintField(Graphics g) {
		int yCoordinate = x * FIELD_SIZE + 1;
		int xCoordinate = y * FIELD_SIZE + 1;
		
		if(isCovered()) {
			g.setColor(Color.CYAN);
			g.fillRect(xCoordinate, yCoordinate, FIELD_SIZE - 2, FIELD_SIZE - 2);
		}
		
		if(isOpened()) {
			if(mineValue > 0) {
				g.setColor(Color.WHITE);
				g.fillRect(xCoordinate, yCoordinate, FIELD_SIZE - 2, FIELD_SIZE - 2);
				g.setColor(Color.BLACK);
				g.drawString(mineValue + "", y * FIELD_SIZE + FIELD_SIZE / 2, x * FIELD_SIZE + FIELD_SIZE / 2);
				
			} else if(mineValue == -100) {
				g.setColor(Color.RED);
				g.fillRect(xCoordinate, yCoordinate, FIELD_SIZE - 2, FIELD_SIZE - 2);
				
			} else if(mineValue == 0) {
				g.setColor(Color.WHITE);
				g.fillRect(xCoordinate, yCoordinate, FIELD_SIZE - 2, FIELD_SIZE - 2);
				
			}
		}

		if(isMarked()) {
			g.setColor(Color.CYAN);
			g.fillRect(xCoordinate, yCoordinate, FIELD_SIZE - 2, FIELD_SIZE - 2);
			g.setColor(Color.MAGENTA);
			g.drawString("?", y * FIELD_SIZE + FIELD_SIZE / 2, x * FIELD_SIZE + FIELD_SIZE / 2);
		}
	}
}
