package backend.academy.maze;

import java.util.Random;
import lombok.Getter;

public abstract class Maze {
    @Getter
    protected Cell[][] grid;
    protected int rows;
    protected int cols;
    protected Random random;

    abstract public void generateMaze();

    protected Maze(int rows, int cols, boolean filledWithWalls) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new Cell[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = new Cell(filledWithWalls);
            }
        }
        this.random = new Random();
        generateMaze();
    }

    protected void removeWall(int row1, int col1, int row2, int col2) {
        if (row1 == row2) {
            if (col1 < col2) {
                grid[row1][col1].rightWall(false);
                grid[row2][col2].leftWall(false);
            } else {
                grid[row1][col1].leftWall(false);
                grid[row2][col2].rightWall(false);
            }
        } else if (col1 == col2) {
            if (row1 < row2) {
                grid[row1][col1].downWall(false);
                grid[row2][col2].upWall(false);
            } else {
                grid[row1][col1].upWall(false);
                grid[row2][col2].downWall(false);
            }
        }
    }
}
