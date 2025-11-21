package backend.academy.maze.generator;

import backend.academy.maze.Cell;


public record Wall(Cell cell1, Cell cell2) {
}
