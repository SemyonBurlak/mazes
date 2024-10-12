package backend.academy.maze;

public class BinaryTreeMaze extends Maze {

    public BinaryTreeMaze(int rows, int cols) {
        super(rows, cols, true);
    }

    @Override
    public void generateMaze() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                boolean canMoveUp = row > 0;
                boolean canMoveRight = col < cols - 1;

                if (canMoveRight && canMoveUp) {
                    if (random.nextBoolean()) {
                        removeWall(row, col, row - 1, col);
                    } else {
                        removeWall(row, col, row, col + 1);
                    }
                } else if (canMoveUp) {
                    removeWall(row, col, row - 1, col);
                } else if (canMoveRight) {
                    removeWall(row, col, row, col + 1);
                }
            }
        }
    }


}
