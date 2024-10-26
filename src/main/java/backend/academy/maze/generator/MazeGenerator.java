package backend.academy.maze.generator;

import backend.academy.maze.Maze;

/**
 * An abstract base class for maze generation algorithms. It defines the basic properties for a maze generator.
 * Subclasses must implement the abstract method `generateMaze()` to provide their specific maze generation logic.
 */
public interface MazeGenerator {

    /**
     * Abstract method that subclasses must implement to generate a maze.
     *
     * @return A Maze object representing the generated maze.
     */
    Maze generateMaze(Maze maze);

    boolean isFilledWithWalls();
}
