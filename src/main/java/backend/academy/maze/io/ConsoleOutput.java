package backend.academy.maze.io;

import backend.academy.maze.Cell;
import backend.academy.maze.Maze;
import backend.academy.maze.Terrain;
import backend.academy.maze.game.GenerationAlgorithmOption;
import backend.academy.maze.game.SolverAlgorithmOption;
import backend.academy.maze.game.Submenu;
import java.io.PrintStream;
import java.util.List;

public class ConsoleOutput {

    private final PrintStream printStream;

    public ConsoleOutput(PrintStream printStream) {
        this.printStream = printStream;
    }

    public void renderMainMenu(
        int[] mazeDimensions,
        GenerationAlgorithmOption generationAlgorithmOption,
        List<String> mainMenuOptions
    ) {

        printStream.println(
            """
                +================+
                |                |
                | MAZE GENERATOR |
                |                |
                +================+
                """
        );

        renderMenuOption(mainMenuOptions);

        printStream.println();

        printStream.println("MAZE SIZE: " + mazeDimensions[1] + " x " + mazeDimensions[0]);
        printStream.println("MAZE GENERATION ALGORITHM: " + generationAlgorithmOption.optionName());

        printStream.println();

        printExitOption();
    }

    public void renderSolverMenu(
        SolverAlgorithmOption solverAlgorithmOption,
        Cell startCell,
        Cell endCell,
        List<String> solverOptions
    ) {
        printStream.println(
            """
                +=============+
                |             |
                | MAZE SOLVER |
                |             |
                +=============+
                """
        );

        renderMenuOption(solverOptions);
        printStream.println();

        printStream.println("SOLVER ALGORITHM: " + solverAlgorithmOption.optionName());
        printStream.println("START CELL: " + "(" + startCell.col() + ", " + startCell.row() + ")");
        printStream.println("END CELL: " + "(" + endCell.col() + ", " + endCell.row() + ")");

        printStream.println();
        printExitOption();
    }

    public void renderMaze(Maze maze) {
        int rows = maze.height();
        int cols = maze.width();
        Symbol[][] intersectionSymbolsSymbols = getIntersectionSymbols(maze);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                printStream.print(intersectionSymbolsSymbols[row][col]);
                printStream.print(
                    maze.getCell(row, col).upWall() ? WallSymbol.HORIZONTAL_WALL : WallSymbol.HORIZONTAL_PATH);
            }
            printStream.print(intersectionSymbolsSymbols[row][cols]);
            printStream.println();
            for (int col = 0; col < cols; col++) {
                Cell cell = maze.getCell(row, col);
                printStream.print(cell.leftWall() ? WallSymbol.VERTICAL_WALL : WallSymbol.VERTICAL_PATH);
                printStream.print(getCellSymbol(cell));
            }
            printStream.print(
                maze.getCell(row, cols - 1).rightWall() ? WallSymbol.VERTICAL_WALL : WallSymbol.VERTICAL_PATH);
            printStream.println();
        }
        for (int col = 0; col < cols; col++) {
            printStream.print(intersectionSymbolsSymbols[rows][col]);
            printStream.print(
                maze.getCell(rows - 1, col).downWall() ? WallSymbol.HORIZONTAL_WALL : WallSymbol.HORIZONTAL_PATH);
        }
        printStream.print(intersectionSymbolsSymbols[rows][cols]);
        printStream.println();
    }

    public void renderOptionMenu(Submenu submenu, List<String> options) {
        printStream.println(submenu.submenuName());

        printStream.println();
        renderMenuOption(options);
        printStream.println();
        printExitOption();
    }

    public void printCustomMazeSizeSelectionMessage(int min, int max) {
        printStream.println("ENTER THE DIMENSIONS OF THE MAZE (MIN SIDE LENGTH: " + min + ", MAX: " + max + "):");
    }

    public void printCellSelectionMessage() {
        printStream.println("ENTER COORDINATES");
    }

    public void pathNotFoundMessage() {
        printStream.println("PATH NOT FOUND");
    }

    public void printIncorrectOptionMessage() {
        printStream.println("INCORRECT OPTION");
    }

    private Symbol[][] getIntersectionSymbols(Maze maze) {

        Symbol[][] symbols = new IntersectionSymbol[maze.height() + 1][maze.width() + 1];

        Intersection[][] intersectionGrid = maze.generateIntersectionGrid();

        for (int row = 0; row < intersectionGrid.length; row++) {
            for (int col = 0; col < intersectionGrid[row].length; col++) {
                Intersection intersection = intersectionGrid[row][col];
                boolean[] walls =
                    {intersection.rightWall(), intersection.upWall(), intersection.leftWall(), intersection.downWall()};

                int bitMask = getBitMask(walls);

                for (IntersectionSymbol symbol : IntersectionSymbol.values()) {
                    if (bitMask == symbol.bitMask()) {
                        symbols[row][col] = symbol;
                    }
                }
            }
        }
        return symbols;
    }

    private void renderMenuOption(List<String> options) {
        for (int i = 0; i < options.size(); i++) {
            printStream.println("[" + (i + 1) + "] " + options.get(i));
        }
    }

    private BitMaskSymbol getCellSymbol(Cell cell) {

        boolean[] cellConditions = {cell.filled(), cell.terrain() == Terrain.COIN, cell.terrain() == Terrain.SWAMP};

        int bitMask = getBitMask(cellConditions);

        for (BitMaskSymbol symbol : CellSymbol.values()) {
            if (bitMask == symbol.bitMask()) {
                return symbol;
            }
        }
        return null;
    }

    private void printExitOption() {
        printStream.println("[0] EXIT");
    }

    private int getBitMask(boolean[] booleans) {
        int bitMask = 0;
        for (int i = 0; i < booleans.length; i++) {
            bitMask += (booleans[i] ? 1 : 0) << booleans.length - i - 1;
        }
        return bitMask;
    }
}






