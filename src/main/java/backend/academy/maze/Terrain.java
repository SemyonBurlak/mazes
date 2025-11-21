package backend.academy.maze;

import backend.academy.maze.game.Settings;
import lombok.Getter;

@Getter
public enum Terrain {
    DEFAULT(Settings.DEFAULT_CELL_COST),
    COIN(Settings.COIN_CELL_COST),
    SWAMP(Settings.SWAMP_CELL_COST);

    private final int cellCost;

    Terrain(int cellCost) {
        this.cellCost = cellCost;
    }
}
