package backend.academy.maze.game;

import lombok.Getter;

@Getter
public enum GenerationAlgorithmOption implements Option {
    PRIM("PRIM'S ALGORITHM"),
    BFS("BFS ALGORITHM");

    private final String optionName;

    GenerationAlgorithmOption(final String optionName) {
        this.optionName = optionName;
    }

}


