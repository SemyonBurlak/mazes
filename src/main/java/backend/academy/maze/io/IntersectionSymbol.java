package backend.academy.maze.io;

import lombok.Getter;

public enum IntersectionSymbol implements BitMaskSymbol, Symbol {
    EMPTY_INTERSECTION(" ", 0b0000),

    RIGHT_LEFT_INTERSECTION("─", 0b1010),

    UPPER_DOWN_INTERSECTION("│", 0b0101),

    RIGHT_INTERSECTION("╶", 0b1000),
    UPPER_INTERSECTION("╵", 0b0100),
    LEFT_INTERSECTION("╴", 0b0010),
    DOWN_INTERSECTION("╷", 0b0001),

    RIGHT_DOWN_INTERSECTION("╭", 0b1001),
    LEFT_DOWN_INTERSECTION("╮", 0b0011),
    RIGHT_UPPER_INTERSECTION("╰", 0b1100),
    LEFT_UPPER_INTERSECTION("╯", 0b0110),

    RIGHT_UPPER_DOWN_INTERSECTION("├", 0b1101),
    RIGHT_LEFT_DOWN_INTERSECTION("┬", 0b1011),
    UPPER_LEFT_DOWN_INTERSECTION("┤", 0b0111),
    RIGHT_UPPER_LEFT_INTERSECTION("┴", 0b1110),
    FULL_INTERSECTION("┼", 0b1111);

    private final String symbol;

    @Getter
    private final int bitMask; // RIGHT WALL, UPPER WALL, LEFT WALL, DOWN WALL

    IntersectionSymbol(final String symbol, int bitMask) {
        this.symbol = symbol;
        this.bitMask = bitMask;
    }

    @Override
    public String toString() {
        return symbol;
    }
}
