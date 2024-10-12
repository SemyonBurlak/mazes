package backend.academy.maze;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class EllerMaze extends Maze {

    public EllerMaze(int rows, int cols) {
        super(rows, cols, true);
    }

    @Override
    public void generateMaze() {
        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };
        Stack<int[]> stack = new Stack<>();
        boolean[][] visitedCells = new boolean[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                visitedCells[i][j] = false;
            }
        }
        stack.push(new int[] {0, 0});
        visitedCells[0][0] = true;

        while (!stack.isEmpty()) {
            int[] coords = stack.peek();
            List<int[]> neighbors = new ArrayList<>();
            for (int[] direction : directions) {

                int x = coords[0] + direction[0];
                int y = coords[1] + direction[1];
                if (0 <= x && x < cols && 0 <= y && y < rows && !visitedCells[y][x]) {
                    neighbors.add(new int[] {x, y});
                }
            }
            if (!neighbors.isEmpty()) {
                int[] newCoords = neighbors.get(random.nextInt(neighbors.size()));
                removeWall(coords[0], coords[1], newCoords[0], newCoords[1]);
                visitedCells[newCoords[1]][newCoords[0]] = true;
                stack.push(newCoords);
            } else {
                stack.pop();
            }
        }
    }
}

