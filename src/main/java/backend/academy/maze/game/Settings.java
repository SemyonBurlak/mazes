package backend.academy.maze.game;

import backend.academy.maze.Cell;
import java.nio.file.Path;
import java.util.Properties;
import java.util.Random;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Settings {

    private final static Properties PROPERTIES = new ConfigLoader().getProperties(Path.of(
        "src/main/resources/config.properties"));

    public final static int BOTTOM_MAZE_SIZE_LIMIT;
    public final static int TOP_MAZE_SIZE_LIMIT;

    public final static int DEFAULT_CELL_COST;

    public final static float COIN_PROBABILITY;
    public final static int COIN_CELL_COST;

    public final static float SWAMP_PROBABILITY;
    public final static int SWAMP_CELL_COST;

    public final static MazeSizeOption DEFAULT_MAZE_SIZE;
    public final static GenerationAlgorithmOption DEFAULT_MAZE_GENERATION_ALGORITHM;
    public final static SolverAlgorithmOption DEFAULT_SOLVER;

    public final static String GREEN_COLOR = "\033[0;32m";
    public final static String RESET_COLOR = "\033[0m";

    public final static int GENERATE_MAZE_OPTION = 1;
    public final static int SELECT_MAZE_SIZE_OPTION = 2;
    public final static int SELECT_MAZE_GENERATION_ALGORITHM = 3;

    public final static int SOLVE_MAZE_OPTION = 1;
    public final static int SELECT_SOLVER_OPTION = 2;
    public final static int SELECT_PATH_POINTS_OPTION = 3;

    public final static int EXIT_OPTION = 0;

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
