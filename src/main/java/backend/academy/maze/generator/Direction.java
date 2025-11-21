package backend.academy.maze.generator;

import lombok.Getter;

@Getter
public enum Direction {
    RIGHT(new int[]{0, 1}),
    UP(new int[]{-1, 0}),
    LEFT(new int[]{0, -1}),
    DOWN(new int[]{1, 0});

    private final int[] shift;

    Direction(int[] shift) {
        this.shift = shift;
    }
}
