package backend.academy.maze.io;

import backend.academy.maze.game.Settings;
import lombok.Getter;

public enum CellSymbol implements BitMaskSymbol, Symbol {
    EMPTY_CELL("   ", 0b000),

    FILLED_CELL(" " + Settings.GREEN_COLOR + "●" + Settings.RESET_COLOR + " ", 0b100),

    SWAMP_CELL("▓▓▓", 0b001),
    COIN_CELL("○○○", 0b010),

    FILLED_SWAMP_CELL("▓" + Settings.GREEN_COLOR + "●" + Settings.RESET_COLOR + "▓", 0b101),
    FILLED_COIN_CELL("○" + Settings.GREEN_COLOR + "●" + Settings.RESET_COLOR + "○", 0b110);

    private final String symbol;

    @Getter
    private final int bitMask;

    CellSymbol(String symbol, int bitMask) {
        this.symbol = symbol;
        this.bitMask = bitMask;
    }

    @Override
    public String toString() {
        return symbol;
    }
}
