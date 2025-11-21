package backend.academy.maze;

import backend.academy.maze.game.Game;
import backend.academy.maze.game.Settings;
import backend.academy.maze.io.ConsoleInput;
import backend.academy.maze.io.ConsoleOutput;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Random;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GameTest {
    ByteArrayOutputStream outputStream;
    PrintStream printStream;
    ConsoleOutput consoleOutput;

    ByteArrayInputStream inputStream;
    ConsoleInput consoleInput;

    Random random = new Random(1337L);

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        printStream = new PrintStream(outputStream);
        consoleOutput = new ConsoleOutput(printStream);
    }

    @Test
    void mainMenuRenderTest() {
        inputStream = new ByteArrayInputStream("0\n".getBytes());
        consoleInput = new ConsoleInput(inputStream);

        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();
        String output = outputStream.toString();

        assertTrue(output.contains("MAZE GENERATOR"));
        assertTrue(output.contains("[1] GENERATE MAZE"));
        assertTrue(output.contains("[2] SELECT MAZE SIZE"));
        assertTrue(output.contains("[3] SELECT MAZE GENERATION ALGORITHM"));
        assertTrue(output.contains("[0] EXIT"));
    }

    @Test
    void mainMenuGenerationAlgorithmSelectionTest() {
        inputStream = new ByteArrayInputStream("3\n1\n0\n".getBytes());
        consoleInput = new ConsoleInput(inputStream);

        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        assertTrue(output.contains("BFS ALGORITHM"));
    }

    @Test
    void mainMenuMazeMazeSizeSelectionTest() {
        inputStream = new ByteArrayInputStream("2\n1\n0\n".getBytes());
        consoleInput = new ConsoleInput(inputStream);
        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        assertTrue(output.contains("5 x 5"));
    }

    @Test
    void mainMenuCustomMazeDimensionSelectionTest() {
        inputStream = new ByteArrayInputStream("2\n4\n25\n25\n0".getBytes());
        consoleInput = new ConsoleInput(inputStream);
        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        assertTrue(output.contains("25 x 25"));
    }

    @Test
    void mainMenuIncorrectOptionTest() {
        inputStream = new ByteArrayInputStream("4\n0\n".getBytes());
        consoleInput = new ConsoleInput(inputStream);
        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        assertTrue(output.contains("INCORRECT OPTION"));
    }

    @Test
    void mainMenuIncorrectMazeDimensionsSelectionTest() {
        inputStream = new ByteArrayInputStream("2\n4\n31\n31\n7\n7\n0\n".getBytes());
        consoleInput = new ConsoleInput(inputStream);
        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        assertTrue(output.contains("INCORRECT OPTION"));
        assertTrue(output.contains("7 x 7"));
    }

    @Test
    void mazeSolverMenuTest() {
        inputStream = new ByteArrayInputStream("1\n0\n".getBytes());
        consoleInput = new ConsoleInput(inputStream);
        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        assertTrue(output.contains("""
            ╭───────┬───────────┬───┬───────────┬───╮
            │    ▓▓▓│           │   │        ▓▓▓│   │
            │   ╶───┴───╴   ╶───╯   ╰───╴   ╶───╯   │
            │        ▓▓▓ ▓▓▓ ○○○         ▓▓▓        │
            │   ╭───╴   ╷   ╭───╴   ╷   ╷   ╶───────┤
            │▓▓▓│       │   │▓▓▓ ▓▓▓│○○○│        ○○○│
            │   ╰───╮   │   │   ╷   ╰───┴───────────┤
            │▓▓▓    │   │○○○│▓▓▓│                   │
            │   ╷   ├───╯   ├───╯   ╶───────╮   ╶───┤
            │   │   │       │        ▓▓▓ ▓▓▓│       │
            │   ├───┴───╴   ╰───────┬───╴   │   ╶───┤
            │○○○│                ○○○│       │    ▓▓▓│
            ├───╯   ╭───╴   ╭───╮   │   ╷   ╰───╮   │
            │○○○    │○○○    │▓▓▓│▓▓▓│○○○│▓▓▓    │○○○│
            ├───╴   │   ╶───┤   ╵   ├───╯   ╭───╯   │
            │    ○○○│    ▓▓▓│    ○○○│    ○○○│       │
            │   ╷   │   ╷   │   ╶───┤   ╷   │   ╷   │
            │▓▓▓│   │○○○│▓▓▓│       │   │   │   │○○○│
            │   │   ├───╯   │   ╭───┴───╯   │   │   │
            │   │   │○○○ ▓▓▓│▓▓▓│        ▓▓▓│   │   │
            ╰───┴───┴───────┴───┴───────────┴───┴───╯
            """));
        assertTrue(output.contains("[1] SOLVE MAZE"));
        assertTrue(output.contains("[2] SELECT SOLVER ALGORITHM"));
        assertTrue(output.contains("[3] SELECT PATH POINTS"));
        assertTrue(output.contains("(0, 0)"));
        assertTrue(output.contains("(9, 9)"));
    }

    @Test
    void mazeSolverMenuPathPointsSelectionTest() {
        inputStream = new ByteArrayInputStream("1\n3\n5\n3\n7\n8\n0".getBytes());
        consoleInput = new ConsoleInput(inputStream);
        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        assertTrue(output.contains("(5, 3)"));
        assertTrue(output.contains("(7, 8)"));
    }

    @Test
    void mazeSolverMenuSolverAlgorithmSelectionTest() {
        inputStream = new ByteArrayInputStream("1\n2\n1\n0".getBytes());
        consoleInput = new ConsoleInput(inputStream);
        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        assertTrue(output.contains("A*"));
    }

    @Test
    void mazeSolverMenuIncorrectPathPointSelectionTest() {
        inputStream = new ByteArrayInputStream("1\n3\n11\n11\n2\n7\n8\n2\n0".getBytes());
        consoleInput = new ConsoleInput(inputStream);
        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        assertTrue(output.contains("INCORRECT OPTION"));
        assertTrue(output.contains("(2, 7)"));
        assertTrue(output.contains("(8, 2)"));
    }

    @Test
    void mazeSolverMenuIdenticalPathPointsTest() {
        inputStream = new ByteArrayInputStream(("1\n3\n6\n5\n6\n5\n1\n1\n5\n5\n0").getBytes());
        consoleInput = new ConsoleInput(inputStream);
        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        assertTrue(output.contains("INCORRECT OPTION"));
        assertTrue(output.contains("(1, 1)"));
        assertTrue(output.contains("(5, 5)"));
    }

    @Test
    void mazeSolverMenuSolvedMazeTest() {
        inputStream = new ByteArrayInputStream("1\n1\n".getBytes());
        consoleInput = new ConsoleInput(inputStream);
        Game game = new Game(consoleInput, consoleOutput, random);
        game.init();

        String output = outputStream.toString();

        String solvedMaze = """
            ╭───────┬───────────┬───┬───────────┬───╮
            │ ●  ▓▓▓│           │   │        ▓▓▓│   │
            │   ╶───┴───╴   ╶───╯   ╰───╴   ╶───╯   │
            │ ●   ●  ▓●▓ ▓●▓ ○●○  ●      ▓▓▓        │
            │   ╭───╴   ╷   ╭───╴   ╷   ╷   ╶───────┤
            │▓▓▓│       │   │▓▓▓ ▓●▓│○○○│        ○○○│
            │   ╰───╮   │   │   ╷   ╰───┴───────────┤
            │▓▓▓    │   │○○○│▓▓▓│ ●   ●   ●   ●     │
            │   ╷   ├───╯   ├───╯   ╶───────╮   ╶───┤
            │   │   │       │        ▓▓▓ ▓▓▓│ ●     │
            │   ├───┴───╴   ╰───────┬───╴   │   ╶───┤
            │○○○│                ○○○│       │ ●  ▓●▓│
            ├───╯   ╭───╴   ╭───╮   │   ╷   ╰───╮   │
            │○○○    │○○○    │▓▓▓│▓▓▓│○○○│▓▓▓    │○●○│
            ├───╴   │   ╶───┤   ╵   ├───╯   ╭───╯   │
            │    ○○○│    ▓▓▓│    ○○○│    ○○○│     ● │
            │   ╷   │   ╷   │   ╶───┤   ╷   │   ╷   │
            │▓▓▓│   │○○○│▓▓▓│       │   │   │   │○●○│
            │   │   ├───╯   │   ╭───┴───╯   │   │   │
            │   │   │○○○ ▓▓▓│▓▓▓│        ▓▓▓│   │ ● │
            ╰───┴───┴───────┴───┴───────────┴───┴───╯
            """;

        String newMaze = solvedMaze.replaceAll("●", Settings.GREEN_COLOR + "●" + Settings.RESET_COLOR);

        assertTrue(output.contains(newMaze));
    }
}

