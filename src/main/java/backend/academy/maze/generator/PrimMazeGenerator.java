package backend.academy.maze.generator;

import backend.academy.maze.Cell;
import backend.academy.maze.Maze;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * A class for generating mazes using Prim's algorithm
 * */
public class PrimMazeGenerator implements MazeGenerator {
    Random random;

    public PrimMazeGenerator(Random random) {
        this.random = random;
    }

    public PrimMazeGenerator() {
        this(new Random());
    }

    @Override
    public Maze generateMaze(Maze maze) {
        int rows = maze.height();
        int cols = maze.width();

        Set<Cell> visited = new HashSet<>(); // Keeps track of the visited cells
        List<Wall> walls = new ArrayList<>(); // Stores the walls to be considered for removal

        int startRow = random.nextInt(rows);
        int startCol = random.nextInt(cols);

        // Start from the random cell
        Cell startCell = maze.getCell(startRow, startCol);
        visited.add(startCell);

        // Add all neighboring walls of the starting cell to the list of walls
        maze.getNeighbors(startRow, startCol).forEach(neighbor -> walls.add(new Wall(startCell, neighbor)));

        // Loop until there are no more walls to consider
        while (!walls.isEmpty()) {

            // Remove random wall from the walls list
            Wall wall = walls.remove(random.nextInt(walls.size()));

            // Get neighbor
            Cell cell = wall.cell2();

            // If the neighbor cell (cell2) has already been visited, skip this wall
            if (visited.contains(cell)) {
                continue;
            }

            // Remove the wall to connect the cells and include the neighboring cell in the maze
            maze.removeWall(wall);
            visited.add(cell);

            // Add all the new cell's neighboring walls to the list
            maze.getNeighbors(cell.row(), cell.col()).forEach(neighbor -> walls.add(new Wall(cell, neighbor)));
        }
        return maze;
    }

    @Override
    public boolean isFilledWithWalls() {
        return true;
    }
}
