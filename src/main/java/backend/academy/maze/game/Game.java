package backend.academy.maze.game;

import backend.academy.maze.Cell;
import backend.academy.maze.Maze;
import backend.academy.maze.generator.BFSMazeGenerator;
import backend.academy.maze.generator.MazeGenerator;
import backend.academy.maze.generator.PrimMazeGenerator;
import backend.academy.maze.io.ConsoleInput;
import backend.academy.maze.io.ConsoleOutput;
import backend.academy.maze.solver.AStarSolver;
import backend.academy.maze.solver.BFSSolver;
import backend.academy.maze.solver.Solver;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Random;

/**
 * The Game class is responsible for managing the entire maze game flow.
 * It interacts with the user via console input and output, handles game settings,
 * and allows the player to generate and solve mazes using different algorithms.
 */
public class Game {

    private final Settings settings;

    private final ConsoleInput consoleInput;
    private final ConsoleOutput consoleOutput;

    public Game(InputStream inputStream, PrintStream printStream) {
        this(inputStream, printStream, new Random());
    }

    public Game(ConsoleInput consoleInput, ConsoleOutput consoleOutput, Random random) {
        this.consoleInput = consoleInput;
        this.consoleOutput = consoleOutput;
        settings = new Settings();
        settings.random(random);
    }

    private Game(InputStream inputStream, PrintStream printStream, Random random) {
        consoleInput = new ConsoleInput(inputStream);
        consoleOutput = new ConsoleOutput(printStream);
        settings = new Settings();
        settings.random(random);
    }

    /**
     * Initializes the game by presenting the main menu and handling user choices.
     * The user can generate a maze, select maze size, or choose a maze generation algorithm.
     */
    public void init() {

        List<String> mainMenuOptions = List.of(
            "GENERATE MAZE",
            "SELECT MAZE SIZE",
            "SELECT MAZE GENERATION ALGORITHM"
        );

        // Main menu loop
        loop:
        while (true) {
            int option;
            consoleOutput.renderMainMenu(settings.mazeDimensions(), settings.generationAlgorithmOption(),
                mainMenuOptions);
            while (true) {
                try {
                    option = consoleInput.scanInt(0, mainMenuOptions.size());
                    break;
                } catch (InputMismatchException e) {
                    consoleOutput.printIncorrectOptionMessage();
                    consoleOutput.renderMainMenu(settings.mazeDimensions(), settings.generationAlgorithmOption(),
                        mainMenuOptions);
                }
            }

            switch (option) {
                case Settings.EXIT_OPTION -> {
                    break loop;
                }
                case Settings.GENERATE_MAZE_OPTION -> {
                    showMaze();
                    break loop;
                }
                case Settings.SELECT_MAZE_SIZE_OPTION -> askForMazeSize();
                case Settings.SELECT_MAZE_GENERATION_ALGORITHM -> askForGenerationAlgorithm();
                default -> throw new InputMismatchException();
            }
        }
    }

    /**
     * Generates and displays the maze based on the selected size and algorithm.
     * Allows the user to solve the maze, select a solver algorithm, or specify custom path points.
     */
    private void showMaze() {
        int rows = settings.mazeDimensions()[0];
        int cols = settings.mazeDimensions()[1];

        List<String> mazeOptions = List.of(
            "SOLVE MAZE",
            "SELECT SOLVER ALGORITHM",
            "SELECT PATH POINTS"
        );

        Maze maze = getMaze(rows, cols);
        settings.startCell(maze.getCell(0, 0));
        settings.endCell(maze.getCell(maze.height() - 1, maze.width() - 1));
        // Maze solver loop
        loop:
        while (true) {
            consoleOutput.renderMaze(maze);
            consoleOutput.renderSolverMenu(settings.solverAlgorithmOption(), settings.startCell(), settings.endCell(),
                mazeOptions);
            int option;
            while (true) {
                try {
                    option = consoleInput.scanInt(0, mazeOptions.size());
                    break;
                } catch (InputMismatchException e) {
                    consoleOutput.printIncorrectOptionMessage();
                    consoleOutput.renderMaze(maze);
                    consoleOutput.renderSolverMenu(settings.solverAlgorithmOption(), settings.startCell(),
                        settings.endCell(),
                        mazeOptions);
                }
            }

            switch (option) {
                case Settings.EXIT_OPTION -> {
                    break loop;
                }
                case Settings.SOLVE_MAZE_OPTION -> {
                    if (maze.solveMaze(getSolver(), settings.startCell(), settings.endCell())) {
                        consoleOutput.renderMaze(maze);
                    } else {
                        consoleOutput.pathNotFoundMessage();
                    }
                    break loop;
                }
                case Settings.SELECT_SOLVER_OPTION -> askForSolverAlgorithm();
                case Settings.SELECT_PATH_POINTS_OPTION -> askForPathCellsCoordinates(maze);
                default -> throw new InputMismatchException();
            }

        }
    }

    private Maze getMaze(int rows, int cols) {
        MazeGenerator mazeGenerator;
        // Selects the maze generation algorithm
        switch (settings.generationAlgorithmOption()) {
            case PRIM -> mazeGenerator = new PrimMazeGenerator(settings.random());
            case BFS -> mazeGenerator = new BFSMazeGenerator(settings.random());
            default -> throw new IllegalArgumentException("Generation algorithm have not been chosen");
        }
        // Generate the maze
        return Maze.generateMaze(mazeGenerator, rows, cols, settings.random());
    }

    private Solver getSolver() {
        Solver solver;

        switch (settings.solverAlgorithmOption()) {
            case A_STAR -> solver = new AStarSolver();
            case BFS -> solver = new BFSSolver();
            default -> throw new IllegalArgumentException("Solver algorithm have not been chosen");
        }

        return solver;
    }

    private void askForMazeSize() {
        List<MazeSizeOption> sizes = List.of(MazeSizeOption.values());
        MazeSizeOption mazeSizeOption = selectOptionFromSubmenu(sizes, Submenu.MAZE_SIZE);
        if (mazeSizeOption == null) {
            return;
        }
        settings.mazeSizeOption(mazeSizeOption);
        if (settings.mazeSizeOption().equals(MazeSizeOption.CUSTOM)) {
            askForCustomMazeSize();
        } else {
            settings.mazeDimensions(settings.mazeSizeOption().mazeDimensions());
        }
    }

    private void askForGenerationAlgorithm() {
        List<GenerationAlgorithmOption> algorithms = List.of(GenerationAlgorithmOption.values());
        GenerationAlgorithmOption generationAlgorithmOption =
            selectOptionFromSubmenu(algorithms, Submenu.GENERATION_ALGORITHM);
        if (generationAlgorithmOption != null) {
            settings.generationAlgorithmOption(generationAlgorithmOption);
        }
    }

    private void askForCustomMazeSize() {
        while (true) {
            consoleOutput.renderOptionMenu(Submenu.MAZE_SIZE, Arrays.stream(MazeSizeOption.values()).map(
                MazeSizeOption::toString).toList());
            consoleOutput.printCustomMazeSizeSelectionMessage(Settings.BOTTOM_MAZE_SIZE_LIMIT,
                Settings.TOP_MAZE_SIZE_LIMIT);
            try {
                int[] customMazeDimensions = consoleInput.scanMazeDimensions(Settings.BOTTOM_MAZE_SIZE_LIMIT,
                    Settings.TOP_MAZE_SIZE_LIMIT);
                settings.mazeDimensions(customMazeDimensions);
                break;
            } catch (InputMismatchException e) {
                consoleOutput.printIncorrectOptionMessage();
            }
        }
    }

    private void askForSolverAlgorithm() {
        List<SolverAlgorithmOption> solverAlgorithmOptions = List.of(SolverAlgorithmOption.values());
        SolverAlgorithmOption solverAlgorithmOption =
            selectOptionFromSubmenu(solverAlgorithmOptions, Submenu.MAZE_SOLVER);
        if (solverAlgorithmOption != null) {
            settings.solverAlgorithmOption(solverAlgorithmOption);
        }
    }

    private int[] askForCoordinates(int maxRow, int maxCol) {
        while (true) {
            try {
                consoleOutput.printCellSelectionMessage();
                return consoleInput.scanCoordinates(maxRow, maxCol);
            } catch (InputMismatchException e) {
                consoleOutput.printIncorrectOptionMessage();
            }
        }
    }

    private void askForPathCellsCoordinates(Maze maze) {
        Cell startCell;
        Cell endCell;

        int height = maze.height();
        int width = maze.width();

        while (true) {
            try {
                int[] cell1Coordinates = askForCoordinates(width, height);
                int[] cell2Coordinates = askForCoordinates(width, height);

                if (Arrays.equals(cell1Coordinates, cell2Coordinates)) {
                    throw new IllegalArgumentException("Coordinates are identical");
                }
                startCell = maze.getCell(cell1Coordinates[1], cell1Coordinates[0]);
                endCell = maze.getCell(cell2Coordinates[1], cell2Coordinates[0]);
                settings.startCell(startCell);
                settings.endCell(endCell);
                break;
            } catch (IllegalArgumentException e) {
                consoleOutput.printIncorrectOptionMessage();
            }
        }
    }

    private <T extends Option> T selectOptionFromSubmenu(List<T> options, Submenu submenu) {
        while (true) {
            consoleOutput.renderOptionMenu(submenu, options.stream().map(T::optionName).toList());
            try {
                int selectedOption = consoleInput.scanInt(0, options.size());
                return selectedOption > 0 ? options.get(selectedOption - 1) : null;
            } catch (InputMismatchException e) {
                consoleOutput.printIncorrectOptionMessage();
            }
        }
    }
}
