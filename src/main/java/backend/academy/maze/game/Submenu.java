package backend.academy.maze.game;

import lombok.Getter;

@Getter
public enum Submenu {
    MAZE_SIZE("MAZE SIZE"),
    GENERATION_ALGORITHM("GENERATION ALGORITHM"),
    MAZE_SOLVER("MAZE SOLVER");

    private final String submenuName;

    Submenu(final String submenuName) {
        this.submenuName = submenuName;
    }

}
