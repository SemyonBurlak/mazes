package backend.academy.maze.io;

import backend.academy.maze.Cell;
import lombok.Getter;

@Getter
public class Intersection {
    private final boolean rightWall;
    private final boolean upWall;
    private final boolean leftWall;
    private final boolean downWall;

    public Intersection(Cell rightDownCell, Cell leftUpCell) {
        rightWall = rightDownCell.upWall();
        upWall = leftUpCell.rightWall();
        leftWall = leftUpCell.downWall();
        downWall = rightDownCell.leftWall();
    }
}
