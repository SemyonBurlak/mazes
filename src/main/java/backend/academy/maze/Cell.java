package backend.academy.maze;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Cell {
    private boolean upWall;
    private boolean leftWall;
    private boolean downWall;
    private boolean rightWall;
    private boolean filled;

    public Cell(boolean filledWithWalls) {
        upWall = filledWithWalls;
        leftWall = filledWithWalls;
        downWall = filledWithWalls;
        rightWall = filledWithWalls;
        filled = false;
    }
}
