package backend.academy.maze;

import java.util.ArrayList;
import java.util.List;

public class PrimMaze extends Maze {

    public PrimMaze(int rows, int cols) {
        super(rows, cols, true);
    }

    @Override
    public void generateMaze() {
        List<int[]> walls = new ArrayList<>();

        int startRow = random.nextInt(rows);
        int startCol = random.nextInt(cols);

        grid[startRow][startCol].upWall(false);
        grid[startRow][startCol].downWall(false);
        grid[startRow][startCol].leftWall(false);
        grid[startRow][startCol].rightWall(false);

        addAdjacentWalls(startRow, startCol, walls);

        while (!walls.isEmpty()) {
            int[] wall = walls.remove(random.nextInt(walls.size()));
            int row1 = wall[0];
            int col1 = wall[1];
            int row2 = wall[2];
            int col2 = wall[3];

            if (isInMaze(row1, col1) != isInMaze(row2, col2)) {
                removeWall(row1, col1, row2, col2);

                if (!isInMaze(row1, col1)) {
                    addAdjacentWalls(row1, col1, walls);
                } else {
                    addAdjacentWalls(row2, col2, walls);
                }
            }
        }
    }

    private void addAdjacentWalls(int row, int col, List<int[]> walls) {
        if (row > 0) {
            walls.add(new int[] { row, col, row - 1, col });
        }
        if (row < rows - 1) {
            walls.add(new int[] { row, col, row + 1, col });
        }
        if (col > 0) {
            walls.add(new int[] { row, col, row, col - 1 });
        }
        if (col < cols - 1) {
            walls.add(new int[] { row, col, row, col + 1 });
        }
    }

    private boolean isInMaze(int row, int col) {
        return !grid[row][col].upWall() || !grid[row][col].downWall() ||
            !grid[row][col].leftWall() || !grid[row][col].rightWall();
    }
}
