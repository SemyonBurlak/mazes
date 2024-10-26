package backend.academy.maze;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Cell {

    private final int row;
    private final int col;

    private boolean upWall;
    private boolean leftWall;
    private boolean downWall;
    private boolean rightWall;

    private Terrain terrain;

    private boolean filled;

    private int gCost;
    private int hCost;
    private int fCost;

    public Cell(int row, int col, boolean filledWithWalls) {
        upWall = filledWithWalls;
        leftWall = filledWithWalls;
        downWall = filledWithWalls;
        rightWall = filledWithWalls;
        terrain = Terrain.DEFAULT;
        gCost = Integer.MAX_VALUE;
        this.row = row;
        this.col = col;
    }

    public void calculateFCost() {
        fCost = gCost + hCost;
    }

    @Override
    public String toString() {
        return "(" + row + ", " + col + ")";
    }
}
