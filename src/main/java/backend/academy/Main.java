package backend.academy;

import backend.academy.maze.EllerMaze;
import backend.academy.maze.Maze;
import backend.academy.maze.PrimMaze;
import backend.academy.maze.io.ConsoleOutput;
import lombok.experimental.UtilityClass;

@UtilityClass
public class Main {
    public static void main(String[] args) {
        ConsoleOutput consoleOutput = new ConsoleOutput(System.out);
        Maze maze = new PrimMaze(10, 10);
        consoleOutput.printMaze(maze.grid());
    }
}

