package backend.academy.maze.io;

import backend.academy.maze.Cell;
import org.checkerframework.checker.units.qual.C;
import java.io.PrintStream;
import java.util.Arrays;

public class ConsoleOutput {

    private final PrintStream printStream;

    public ConsoleOutput(PrintStream printStream) {
        this.printStream = printStream;
    }

    public void printMaze(Cell[][] maze) {
        Symbol[][] cornerSymbols = selectCornerSymbols(maze);

        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                printStream.print(cornerSymbols[i][j]);
                printStream.print(maze[i][j].upWall() ? Symbol.HORIZONTAL_WALL : Symbol.HORIZONTAL_PATH);
            }
            printStream.print(cornerSymbols[i][maze[i].length]);
            printStream.println();
            for (int j = 0; j < maze[i].length; j++) {
                printStream.print(maze[i][j].leftWall() ? Symbol.VERTICAL_WALL : Symbol.VERTICAL_PATH);
                printStream.print(maze[i][j].filled() ? Symbol.FILLED_CELL : Symbol.EMPTY_CELL);
            }
            printStream.print(maze[i][maze[i].length - 1].rightWall() ? Symbol.VERTICAL_WALL : Symbol.VERTICAL_PATH);
            printStream.println();
        }
        for (int j = 0; j < maze[0].length; j++) {
            printStream.print(cornerSymbols[maze[maze.length - 1].length][j]);
            printStream.print(maze[maze.length - 1][j].downWall() ? Symbol.HORIZONTAL_WALL : Symbol.HORIZONTAL_PATH);
        }
        printStream.print(cornerSymbols[maze.length][maze[maze.length - 1].length]);

    }

    private Symbol[][] selectCornerSymbols(Cell[][] maze) {
        Cell[][] extendedMaze = new Cell[maze.length + 2][maze[0].length + 2];
        Symbol[][] cornerSymbols = new Symbol[maze.length + 1][maze[0].length + 1];
        for (int i = 0; i < extendedMaze.length; i++) {
            for (int j = 0; j < extendedMaze[i].length; j++) {
                if (i == 0 && j == 0 ||
                    i == extendedMaze.length - 1 && j == extendedMaze[0].length - 1 ||
                    i == 0 && j == extendedMaze[0].length - 1 || i == extendedMaze.length - 1 && j == 0
                ) {
                    extendedMaze[i][j] = new Cell(false);
                } else if (i == 0) {
                    extendedMaze[i][j] = new Cell(false);
                    extendedMaze[i][j].downWall(maze[i][j - 1].upWall());
                } else if (j == 0) {
                    extendedMaze[i][j] = new Cell(false);
                    extendedMaze[i][j].rightWall(maze[i - 1][j].leftWall());
                } else if (i == extendedMaze.length - 1) {
                    extendedMaze[i][j] = new Cell(false);
                    extendedMaze[i][j].upWall(maze[i - 2][j - 1].downWall());
                } else if (j == extendedMaze[0].length - 1) {
                    extendedMaze[i][j] = new Cell(false);
                    extendedMaze[i][j].leftWall(maze[i - 1][j - 2].rightWall());

                } else {
                    extendedMaze[i][j] = maze[i - 1][j - 1];
                }
            }
        }

        for (int i = 1; i < extendedMaze.length; i++) {
            for (int j = 1; j < extendedMaze[i].length; j++) {
                boolean[] walls = {
                    false, // right wall
                    false, // up wall
                    false, // left wall
                    false, // down wall
                };

                walls[0] = extendedMaze[i][j].upWall();
                walls[1] = extendedMaze[i - 1][j - 1].rightWall();
                walls[2] = extendedMaze[i - 1][j - 1].downWall();
                walls[3] = extendedMaze[i][j].leftWall();

                if (walls[0] && walls[1] && walls[2] && walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.FULL_INTERSECTION;
                } else if (!walls[0] && walls[1] && walls[2] && walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.LEFT_INTERSECTION;
                } else if (walls[0] && !walls[1] && walls[2] && walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.DOWN_INTERSECTION;
                } else if (walls[0] && walls[1] && !walls[2] && walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.RIGHT_INTERSECTION;
                } else if (walls[0] && walls[1] && walls[2] && !walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.UPPER_INTERSECTION;
                } else if (!walls[0] && !walls[1] && walls[2] && walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.DOWN_LEFT_CORNER;
                } else if (!walls[0] && walls[1] && !walls[2] && walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.VERTICAL_WALL;
                } else if (!walls[0] && walls[1] && walls[2] && !walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.UPPER_LEFT_CORNER;
                } else if (walls[0] && !walls[1] && !walls[2] && walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.DOWN_RIGHT_CORNER;
                } else if (walls[0] && !walls[1] && walls[2] && !walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.SHORT_HORIZONTAL_WALL;
                } else if (walls[0] && walls[1] && !walls[2] && !walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.UPPER_RIGHT_CORNER;
                } else if (!walls[0] && !walls[1] && !walls[2] && walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.SHORT_DOWN_WALL;
                } else if (!walls[0] && !walls[1] && walls[2] && !walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.SHORT_LEFT_WALL;
                } else if (!walls[0] && walls[1] && !walls[2] && !walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.SHORT_UPPER_WALL;
                } else if (walls[0] && !walls[1] && !walls[2] && !walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.SHORT_RIGHT_WALL;
                } else if (!walls[0] && !walls[1] && !walls[2] && !walls[3]) {
                    cornerSymbols[i - 1][j - 1] = Symbol.VERTICAL_PATH;
                }
            }
        }
        return cornerSymbols;
    }
}

enum Symbol {
    EMPTY_CELL("    "),
    FILLED_CELL(" ▓▓ "),

    HORIZONTAL_PATH("    "),
    VERTICAL_PATH(" "),
    FILLED_HORIZONTAL_PATH(" ▓▓ "),
    FILLED_VERTICAL_PATH("▓"),

    HORIZONTAL_WALL("────"),
    VERTICAL_WALL("│"),

    SHORT_HORIZONTAL_WALL("─"),

    SHORT_RIGHT_WALL("╶"),
    SHORT_UPPER_WALL("╵"),
    SHORT_LEFT_WALL("╴"),
    SHORT_DOWN_WALL("╷"),

    DOWN_RIGHT_CORNER("┌"),
    DOWN_LEFT_CORNER("┐"),
    UPPER_RIGHT_CORNER("└"),
    UPPER_LEFT_CORNER("┘"),

    RIGHT_INTERSECTION("├"),
    DOWN_INTERSECTION("┬"),
    LEFT_INTERSECTION("┤"),
    UPPER_INTERSECTION("┴"),
    FULL_INTERSECTION("┼"),

    CORNER("+");

    private final String symbol;

    Symbol(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}


