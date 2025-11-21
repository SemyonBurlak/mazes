package backend.academy.maze.game;

import lombok.Getter;

@Getter
public enum SolverAlgorithmOption implements Option {
    A_STAR("A*"),
    BFS("BFS (DOES NOT TAKE INTO ACCOUNT THE TERRAIN TYPE)");

    private final String optionName;

    SolverAlgorithmOption(final String optionName) {
        this.optionName = optionName;
    }
}
