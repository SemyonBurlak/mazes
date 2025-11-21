package backend.academy.maze.io;

enum WallSymbol implements Symbol {

    HORIZONTAL_PATH("   "),
    VERTICAL_PATH(" "),

    HORIZONTAL_WALL("───"),
    VERTICAL_WALL("│");

    private final String symbol;

    WallSymbol(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}
