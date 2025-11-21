package backend.academy.maze.generator;

import backend.academy.maze.Cell;
import backend.academy.maze.Maze;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.Stack;

public class BFSMazeGenerator implements MazeGenerator {
    private final Random random;

    public BFSMazeGenerator(Random random) {
        this.random = random;
    }

    public BFSMazeGenerator() {
        this(new Random());
    }

    @Override
    public Maze generateMaze(Maze maze) {
        int rows = maze.height();
        int cols = maze.width();

        Stack<Cell> stack = new Stack<>(); // Stack for implementing algorithm
        Set<Cell> visited = new HashSet<>(); // Tracks visited cells

        int startRow = random.nextInt(rows);
        int startCol = random.nextInt(cols);

        // Start from random cell
        stack.push(maze.getCell(startRow, startCol));
        visited.add(maze.getCell(startRow, startCol));

        while (!stack.isEmpty()) {
            Cell currCell = stack.peek();
            List<Cell> neighbors = maze.getNeighbors(currCell);

            // Remove already visited neighbors from the list
            neighbors.removeIf(visited::contains);

            // If there are unvisited neighbors, choose one randomly
            if (!neighbors.isEmpty()) {
                Cell randomNeighbor = neighbors.get(random.nextInt(neighbors.size()));
                maze.removeWall(new Wall(currCell, randomNeighbor));
                visited.add(randomNeighbor);
                stack.push(randomNeighbor); // Push the random neighbor onto the stack
            } else {
                stack.pop(); // No unvisited neighbors, backtrack by popping the stack
            }
        }
        return maze;
    }

    @Override
    public boolean isFilledWithWalls() {
        return true;
    }
}
