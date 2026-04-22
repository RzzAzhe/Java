package tetris;

public class GameState {
	private int score;
	private int level;
	private int lines;
	private int tetrominoCount;
	private long startTime;
	private long elapsedTime;
	private boolean isPlaying;
	private boolean isPaused;
	
	public GameState() {
		reset();
	}
	
	public void reset() {
		this.score = 0;
		this.level = 1;
		this.lines = 0;
		this.tetrominoCount = 0;
		this.startTime = 0;
		this.elapsedTime = 0;
		this.isPlaying = false;
		this.isPaused = false;
	}
	
	public void startGame() {
		this.startTime = System.currentTimeMillis();
		this.isPlaying = true;
		this.isPaused = false;
	}
	
	public void pauseGame() {
		if (isPlaying && !isPaused) {
			elapsedTime += System.currentTimeMillis() - startTime;
			isPaused = true;
		}
	}
	
	public void resumeGame() {
		if (isPlaying && isPaused) {
			startTime = System.currentTimeMillis();
			isPaused = false;
		}
	}
	
	public void endGame() {
		if (isPlaying) {
			elapsedTime += System.currentTimeMillis() - startTime;
			isPlaying = false;
		}
	}
	
	public void addLines(int lines) {
		this.lines += lines;
		this.tetrominoCount++;
		
		switch (lines) {
			case 1:
				score += 100 * level;
				break;
			case 2:
				score += 300 * level;
				break;
			case 3:
				score += 500 * level;
				break;
			case 4:
				score += 800 * level;
				break;
		}
		
		updateLevel();
	}
	
	private void updateLevel() {
		int newLevel = (lines / 10) + 1;
		if (newLevel != level) {
			level = newLevel;
		}
	}
	
	public int getScore() {
		return score;
	}
	
	public int getLevel() {
		return level;
	}
	
	public int getLines() {
		return lines;
	}
	
	public int getTetrominoCount() {
		return tetrominoCount;
	}
	
	public long getElapsedTime() {
		if (isPlaying && !isPaused) {
			return elapsedTime + (System.currentTimeMillis() - startTime);
		}
		return elapsedTime;
	}
	
	public boolean isPlaying() {
		return isPlaying;
	}
	
	public boolean isPaused() {
		return isPaused;
	}
	
	public String getFormattedTime() {
		long totalSeconds = getElapsedTime() / 1000;
		long minutes = totalSeconds / 60;
		long seconds = totalSeconds % 60;
		return String.format("%02d:%02d", minutes, seconds);
	}
}