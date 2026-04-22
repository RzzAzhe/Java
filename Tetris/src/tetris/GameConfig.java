package tetris;

import java.io.Serializable;

public class GameConfig implements Serializable {
	private static final long serialVersionUID = 1L;
	
	public static final int DIFFICULTY_EASY = 0;
	public static final int DIFFICULTY_MEDIUM = 1;
	public static final int DIFFICULTY_HARD = 2;
	
	public static final int LANGUAGE_CHINESE = 0;
	public static final int LANGUAGE_ENGLISH = 1;
	
	public static final int RESOLUTION_SMALL = 0;
	public static final int RESOLUTION_MEDIUM = 1;
	public static final int RESOLUTION_LARGE = 2;
	
	private int difficulty;
	private int language;
	private int resolution;
	private int cellSize;
	
	public GameConfig() {
		this.difficulty = DIFFICULTY_MEDIUM;
		this.language = LANGUAGE_CHINESE;
		this.resolution = RESOLUTION_MEDIUM;
		this.cellSize = 25;
	}
	
	public int getDifficulty() {
		return difficulty;
	}
	
	public void setDifficulty(int difficulty) {
		this.difficulty = difficulty;
	}
	
	public int getLanguage() {
		return language;
	}
	
	public void setLanguage(int language) {
		this.language = language;
	}
	
	public int getResolution() {
		return resolution;
	}
	
	public void setResolution(int resolution) {
		this.resolution = resolution;
		switch(resolution) {
			case RESOLUTION_SMALL:
				cellSize = 20;
				break;
			case RESOLUTION_MEDIUM:
				cellSize = 25;
				break;
			case RESOLUTION_LARGE:
				cellSize = 30;
				break;
		}
	}
	
	public int getCellSize() {
		return cellSize;
	}
	
	public int getSpeedMultiplier() {
		switch(difficulty) {
			case DIFFICULTY_EASY:
				return 2;
			case DIFFICULTY_MEDIUM:
				return 1;
			case DIFFICULTY_HARD:
				return 0;
			default:
				return 1;
		}
	}
	
	public String getDifficultyText() {
		switch(language) {
			case LANGUAGE_CHINESE:
				switch(difficulty) {
					case DIFFICULTY_EASY: return "简单";
					case DIFFICULTY_MEDIUM: return "中等";
					case DIFFICULTY_HARD: return "困难";
					default: return "中等";
				}
			case LANGUAGE_ENGLISH:
				switch(difficulty) {
					case DIFFICULTY_EASY: return "Easy";
					case DIFFICULTY_MEDIUM: return "Medium";
					case DIFFICULTY_HARD: return "Hard";
					default: return "Medium";
				}
			default:
				return "中等";
		}
	}
	
	public String getResolutionText() {
		switch(language) {
			case LANGUAGE_CHINESE:
				switch(resolution) {
					case RESOLUTION_SMALL: return "小";
					case RESOLUTION_MEDIUM: return "中";
					case RESOLUTION_LARGE: return "大";
					default: return "中";
				}
			case LANGUAGE_ENGLISH:
				switch(resolution) {
					case RESOLUTION_SMALL: return "Small";
					case RESOLUTION_MEDIUM: return "Medium";
					case RESOLUTION_LARGE: return "Large";
					default: return "Medium";
				}
			default:
				return "中";
		}
	}
}