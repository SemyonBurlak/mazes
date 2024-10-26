package backend.academy.maze.game;

import lombok.Getter;

@Getter
public enum MazeSizeOption implements Option {
    SMALL("SMALL", new int[] {5, 5}),
    MEDIUM("MEDIUM", new int[] {10, 10}),
    BIG("BIG", new int[] {15, 15}),
    CUSTOM("CUSTOM", null);

    private final int[] mazeDimensions;
    private final String optionName;

    MazeSizeOption(String optionName, int[] mazeDimensions) {
        this.mazeDimensions = mazeDimensions;
        this.optionName = optionName;
    }
}
