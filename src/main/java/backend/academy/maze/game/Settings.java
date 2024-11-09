package backend.academy.maze.game;

import backend.academy.maze.Cell;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import backend.academy.maze.generator.BFSMazeGenerator;
import backend.academy.maze.generator.MazeGenerator;
import backend.academy.maze.generator.PrimMazeGenerator;
import backend.academy.maze.solver.AStarSolver;
import backend.academy.maze.solver.BFSSolver;
import backend.academy.maze.solver.Solver;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Settings {

    private static final Properties PROPERTIES = new ConfigLoader().getProperties(Path.of(
        "src/main/resources/config.properties"));

    public static final int BOTTOM_MAZE_SIZE_LIMIT;
    public static final int TOP_MAZE_SIZE_LIMIT;

    public static final int DEFAULT_CELL_COST;

    public static final float COIN_PROBABILITY;
    public static final int COIN_CELL_COST;

    public static final float SWAMP_PROBABILITY;
    public static final int SWAMP_CELL_COST;

    public static final MazeSizeOption DEFAULT_MAZE_SIZE;
    public static final GenerationAlgorithmOption DEFAULT_MAZE_GENERATION_ALGORITHM;
    public static final SolverAlgorithmOption DEFAULT_SOLVER;

    public static final String GREEN_COLOR = "\033[0;32m";
    public static final String RESET_COLOR = "\033[0m";

    public static final int GENERATE_MAZE_OPTION = 1;
    public static final int SELECT_MAZE_SIZE_OPTION = 2;
    public static final int SELECT_MAZE_GENERATION_ALGORITHM = 3;

    public static final int SOLVE_MAZE_OPTION = 1;
    public static final int SELECT_SOLVER_OPTION = 2;
    public static final int SELECT_PATH_POINTS_OPTION = 3;

    public static final int EXIT_OPTION = 0;

    private Random random;

    private MazeSizeOption mazeSizeOption;
    private int[] mazeDimensions;

    private GenerationAlgorithmOption generationAlgorithmOption;
    private SolverAlgorithmOption solverAlgorithmOption;

    private Cell startCell;
    private Cell endCell;

    static {
        BOTTOM_MAZE_SIZE_LIMIT = Integer.parseInt(PROPERTIES.getProperty("bottom_maze_size_limit"));
        TOP_MAZE_SIZE_LIMIT = Integer.parseInt(PROPERTIES.getProperty("top_maze_size_limit"));
        DEFAULT_CELL_COST = Integer.parseInt(PROPERTIES.getProperty("default_cell_cost"));
        COIN_PROBABILITY = Float.parseFloat(PROPERTIES.getProperty("coin_probability"));
        COIN_CELL_COST = Integer.parseInt(PROPERTIES.getProperty("coin_cell_cost"));
        SWAMP_PROBABILITY = Float.parseFloat(PROPERTIES.getProperty("swamp_probability"));
        SWAMP_CELL_COST = Integer.parseInt(PROPERTIES.getProperty("swamp_cell_cost"));
        switch (PROPERTIES.getProperty("default_maze_size")) {
            case "small" -> DEFAULT_MAZE_SIZE = MazeSizeOption.SMALL;
            case "medium" -> DEFAULT_MAZE_SIZE = MazeSizeOption.MEDIUM;
            case "big" -> DEFAULT_MAZE_SIZE = MazeSizeOption.BIG;
            default -> throw new RuntimeException("Default maze size is not correct");
        }
        switch (PROPERTIES.getProperty("default_maze_generation_algorithm")) {
            case "prim" -> DEFAULT_MAZE_GENERATION_ALGORITHM = GenerationAlgorithmOption.PRIM;
            case "bfs" -> DEFAULT_MAZE_GENERATION_ALGORITHM = GenerationAlgorithmOption.BFS;
            default -> throw new RuntimeException("Default maze generation algorithm is not correct");
        }
        switch (PROPERTIES.getProperty("default_solver")) {
            case "astar" -> DEFAULT_SOLVER = SolverAlgorithmOption.A_STAR;
            case "bfs" -> DEFAULT_SOLVER = SolverAlgorithmOption.BFS;
            default -> throw new RuntimeException("Default solver is not correct");
        }

        if (SWAMP_PROBABILITY + COIN_PROBABILITY > 1) {
            throw new RuntimeException("SWAMP_PROBABILITY + COIN_PROBABILITY > 1");
        }

    }

    public Settings() {
        mazeSizeOption = DEFAULT_MAZE_SIZE;
        mazeDimensions = mazeSizeOption.mazeDimensions();

        generationAlgorithmOption = DEFAULT_MAZE_GENERATION_ALGORITHM;
        solverAlgorithmOption = DEFAULT_SOLVER;
    }

}
