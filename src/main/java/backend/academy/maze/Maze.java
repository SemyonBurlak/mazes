package backend.academy.maze;

import backend.academy.maze.game.Settings;
import backend.academy.maze.generator.Direction;
import backend.academy.maze.generator.MazeGenerator;
import backend.academy.maze.generator.Wall;
import backend.academy.maze.io.Intersection;
import backend.academy.maze.solver.Solver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import lombok.Getter;

/**
 * The Maze class represents a grid-based maze, with each cell potentially having walls.
 * It also supports maze solving and wall manipulation.
 */
@Getter
public class Maze {
    private final Cell[][] grid;

    private final int height;
    private final int width;

    private final Random random;

    public Maze(int height, int width, boolean filledWithWalls) {
        this(height, width, filledWithWalls, new Random());
    }

    public Maze(int height, int width, boolean filledWithWalls, Random random) {
        this.height = height;
        this.width = width;
        this.grid = new Cell[height][width];
        this.random = random;
        generateEmptyMaze(filledWithWalls);

    }

    public static Maze generateMaze(MazeGenerator mazeGenerator, int rows, int cols, Random random) {
        Maze maze = new Maze(rows, cols, mazeGenerator.isFilledWithWalls(), random);
        return mazeGenerator.generateMaze(maze);
    }

    public static Maze generateMaze(MazeGenerator mazeGenerator, int rows, int cols) {
        return generateMaze(mazeGenerator, rows, cols, new Random());
    }

    /**
     * Solves the maze using the provided solver.
     * The solver algorithm finds a path from the start cell to the end cell.
     *
     * @param solver    The algorithm used to solve the maze.
     * @param startCell The starting cell.
     * @param endCell   The ending cell.
     * @return true if a solution is found, otherwise false.
     */
    public boolean solveMaze(Solver solver, Cell startCell, Cell endCell) {
        List<Cell> cells = solver.solve(this, startCell, endCell);
        if (cells.isEmpty()) {
            return false; // Return false if no path is found
        }
        // Mark the path cells as "filled" (part of the solution)
        for (Cell cell : cells) {
            getCell(cell.row(), cell.col()).filled(true);
        }
        return true;
    }

    /**
     * Generates a grid of intersections for visualizing the maze structure.
     * The intersection grid is one row and column larger than the maze grid.
     *
     * @return A 2D array of Intersection objects.
     */
    public Intersection[][] generateIntersectionGrid() {
        Intersection[][] intersectionGrid = new Intersection[height + 1][width + 1];
        Cell[][] extendedGrid = generateExtendedMazeGrid(); // An extended version of the maze grid for intersections

        for (int row = 1; row < height + 2; row++) {
            for (int col = 1; col < width + 2; col++) {
                intersectionGrid[row - 1][col - 1] =
                    new Intersection(extendedGrid[row][col], extendedGrid[row - 1][col - 1]);
            }
        }
        return intersectionGrid;
    }

    public Cell getCell(int row, int col) {
        return grid[row][col];
    }

    /**
     * Removes a wall between two neighboring cells in the maze.
     *
     * @param wall The wall object representing the connection between two cells.
     */
    public void removeWall(Wall wall) {
        Cell cell1 = wall.cell1();
        Cell cell2 = wall.cell2();

        if (cell1.row() == cell2.row()) {
            switch (cell1.col() - cell2.col()) {
                case 1 -> removeWallByDir(cell1.row(), cell1.col(), Direction.LEFT);
                case -1 -> removeWallByDir(cell1.row(), cell1.col(), Direction.RIGHT);
                default -> throw new IllegalArgumentException(
                    "Invalid wall. Cells coordinates: (" + wall.cell1().row() + ", " + wall.cell1().col() + ")" + "("
                        + wall.cell2().row() + ", " + wall.cell2().col() + ")");
            }
        }
        if (cell1.col() == cell2.col()) {
            switch (cell1.row() - cell2.row()) {
                case 1 -> removeWallByDir(cell1.row(), cell1.col(), Direction.UP);
                case -1 -> removeWallByDir(cell1.row(), cell1.col(), Direction.DOWN);
                default -> throw new IllegalArgumentException("Invalid wall " + wall);
            }
        }
    }

    public void setWall(Wall wall) {
        Cell cell1 = wall.cell1();
        Cell cell2 = wall.cell2();

        int[] shift = {cell2.row() - cell1.row(), cell2.col() - cell1.col()};

        if (Math.abs(shift[0] + shift[1]) != 1) {
            throw new IllegalArgumentException("Cells are not neighbors");
        }

        for (Direction direction : Direction.values()) {
            if (Arrays.equals(shift, direction.shift())) {
                switch (direction) {
                    case RIGHT -> {
                        cell1.rightWall(true);
                        cell2.leftWall(true);
                    }
                    case UP -> {
                        cell1.upWall(true);
                        cell2.downWall(true);
                    }
                    case LEFT -> {
                        cell1.leftWall(true);
                        cell2.rightWall(true);
                    }
                    case DOWN -> {
                        cell1.downWall(true);
                        cell2.upWall(true);
                    }
                    default -> {
                    }
                }
            }
        }
    }

    public List<Cell> getNeighbors(Cell cell) {
        return getNeighbors(cell.row(), cell.col());
    }

    /**
     * Returns the neighboring cells of a given row and column.
     *
     * @param row The row index.
     * @param col The column index.
     * @return A list of neighboring cells.
     */
    public List<Cell> getNeighbors(int row, int col) {
        if (row < 0 || row >= height || col < 0 || col >= width) {
            return List.of();
        }

        List<Cell> neighbors = new ArrayList<>();

        if (row > 0) {
            neighbors.add(grid[row - 1][col]);
        }
        if (row < height - 1) {
            neighbors.add(grid[row + 1][col]);
        }
        if (col > 0) {
            neighbors.add(grid[row][col - 1]);
        }
        if (col < width - 1) {
            neighbors.add(grid[row][col + 1]);
        }

        return neighbors;
    }

    public boolean isWallBetween(Cell cell1, Cell cell2) {
        int dRow = cell2.row() - cell1.row();
        int dCol = cell2.col() - cell1.col();
        if (Math.abs(dRow) + Math.abs(dCol) != 1) {
            throw new IllegalArgumentException("Not neighbors");
        }
        int[] shift = {dRow, dCol};
        boolean wall = true;
        for (Direction direction : Direction.values()) {
            if (Arrays.equals(shift, direction.shift())) {
                switch (direction) {
                    case RIGHT -> wall = cell1.rightWall();
                    case UP -> wall = cell1.upWall();
                    case LEFT -> wall = cell1.leftWall();
                    case DOWN -> wall = cell1.downWall();
                    default -> {
                    }
                }
            }
        }
        return wall;
    }

    /**
     * Removes a wall in a specific direction between two cells.
     *
     * @param row       The row index of the starting cell.
     * @param col       The column index of the starting cell.
     * @param direction The direction of the wall to be removed.
     */
    private void removeWallByDir(int row, int col, Direction direction) {
        int newRow = row + direction.shift()[0];
        int newCol = col + direction.shift()[1];
        switch (direction) {
            case RIGHT -> {
                if (col >= width - 1) {
                    break;
                }
                grid[row][col].rightWall(false);
                grid[newRow][newCol].leftWall(false);
            }
            case UP -> {
                if (row <= 0) {
                    break;
                }
                grid[row][col].upWall(false);
                grid[newRow][newCol].downWall(false);
            }
            case LEFT -> {
                if (col <= 0) {
                    break;
                }
                grid[row][col].leftWall(false);
                grid[newRow][newCol].rightWall(false);
            }
            case DOWN -> {
                if (row >= height - 1) {
                    break;
                }
                grid[row][col].downWall(false);
                grid[newRow][newCol].upWall(false);
            }
            default -> {
            }
        }
    }

    /**
     * Generates an empty maze grid, initializing cells and randomly assigning terrain.
     * The terrain could be SWAMP or COIN based on given probabilities.
     */
    private void generateEmptyMaze(boolean filledWithWalls) {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[row][col] = new Cell(row, col, filledWithWalls);
                if (!filledWithWalls) {
                    if (row == 0) {
                        grid[row][col].upWall(true);
                    }
                    if (row == height - 1) {
                        grid[row][col].downWall(true);
                    }
                    if (col == 0) {
                        grid[row][col].leftWall(true);
                    }
                    if (col == width - 1) {
                        grid[row][col].rightWall(true);
                    }
                }
                float randomFloat = random.nextFloat();
                if (0 < randomFloat && randomFloat < Settings.SWAMP_PROBABILITY) {
                    grid[row][col].terrain(Terrain.SWAMP);
                } else if (Settings.SWAMP_PROBABILITY <= randomFloat
                    && randomFloat < Settings.SWAMP_PROBABILITY + Settings.COIN_PROBABILITY) {
                    grid[row][col].terrain(Terrain.COIN);
                }
            }
        }
    }

    /**
     * Generates an extended version of the maze grid with boundary cells.
     *
     * @return The extended maze grid with added rows and columns.
     */
    private Cell[][] generateExtendedMazeGrid() {
        Cell[][] extendedGrid = new Cell[height + 2][width + 2];

        // Fill the extended grid with either real or boundary cells
        for (int row = 0; row < height + 2; row++) {
            for (int col = 0; col < width + 2; col++) {
                if (1 <= row && row < height + 1
                    && 1 <= col && col < width + 1) {
                    extendedGrid[row][col] = getCell(row - 1, col - 1);
                } else {
                    extendedGrid[row][col] = new Cell(row, col, false);
                }
            }
        }

        // Set the walls for boundary cells based on neighboring real cells
        for (int row = 0; row < height + 2; row++) {
            for (int col = 0; col < width + 2; col++) {
                if (row == 0) {
                    extendedGrid[row][col].downWall(extendedGrid[row + 1][col].upWall());
                }
                if (col == 0) {
                    extendedGrid[row][col].rightWall(extendedGrid[row][col + 1].leftWall());
                }
                if (row == height + 1) {
                    extendedGrid[row][col].upWall(extendedGrid[row - 1][col].downWall());
                }
                if (col == width + 1) {
                    extendedGrid[row][col].leftWall(extendedGrid[row][col - 1].rightWall());
                }
            }
        }
        return extendedGrid;
    }
}


