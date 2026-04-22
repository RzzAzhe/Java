package tetris;

/**
 * Tetromino class for Tetris game
 * @author Leslie Leung
 */
public class Tetromino {
	protected Cell[] cells;
	protected Cell axis;
	protected Cell[] rotateCells;
	
	/**
	 * Rotate the tetromino counterclockwise
	 * @param axis The axis cell to rotate around
	 * @param rotateCells The cells to rotate
	 */
	protected void anticlockwiseRotate(Cell axis, Cell[] rotateCells) {
		int oldX;
		int oldY;
		int newX;
		int newY;
		
		for(int i = 0; i < 3; i ++) {
			oldX = rotateCells[i].getX();
			oldY = rotateCells[i].getY();
			
			newX = axis.getX() - axis.getY() + oldY;
			newY = axis.getY() + axis.getX() - oldX;
			
			rotateCells[i].setX(newX);
			rotateCells[i].setY(newY);
		}
	}
	
	/**
	 * Rotate the tetromino clockwise
	 * @param axis The axis cell to rotate around
	 * @param rotateCells The cells to rotate
	 */
	protected void clockwiseRotate(Cell axis, Cell[] rotateCells) {
		int oldX;
		int oldY;
		int newX;
		int newY;
		
		for(int i = 0; i < 3; i ++) {
			oldX = rotateCells[i].getX();
			oldY = rotateCells[i].getY();
			
			newX = axis.getX() - oldY + axis.getY();
			newY = axis.getY() + oldX - axis.getX();
			
			rotateCells[i].setX(newX);
			rotateCells[i].setY(newY);
		}
	}
	
	/**
	 * Move the tetromino down
	 */
	protected void softDrop() {
		int oldY;
		int newY;
		
		for(int i = 0; i < cells.length; i ++) {
			oldY = cells[i].getY();
			newY = oldY + 1;
			
			cells[i].setY(newY);
		}
	}
	
	/**
	 * Move the tetromino left
	 */
	protected void moveLeft() {
		int oldX;
		int newX;
		
		for(int i = 0; i < cells.length; i ++) {
			oldX = cells[i].getX();
			newX = oldX - 1;
			
			cells[i].setX(newX);
		}
	}
	
	/**
	 * Move the tetromino right
	 */
	protected void moveRight() {
		int oldX;
		int newX;
		
		for(int i = 0; i < cells.length; i ++) {
			oldX = cells[i].getX();
			newX = oldX + 1;
			
			cells[i].setX(newX);
		}
	}
	
	/**
	 * Get the cells of the tetromino
	 * @return Array of cells
	 */
	protected Cell[] getCells() {
		return cells;
	}
	
	/**
	 * Get the axis cell
	 * @return Axis cell
	 */
	protected Cell getAxis() {
		return axis;
	}
	
	/**
	 * Get the cells that need to be rotated
	 * @return Array of cells to rotate
	 */
	protected Cell[] getRotateCells() {
		return rotateCells;
	}
	
	/**
	 * Set the axis cell (cells[0])
	 */
	protected void setAxis() {
		axis = cells[0];
	}
	
	/**
	 * Set the rotate cells (cells[1], cells[2], cells[3])
	 */
	protected void setRotateCells() {
		rotateCells = new Cell[]{cells[1], cells[2], cells[3]};
	}
}