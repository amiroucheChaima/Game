package map;


public enum TileType {
    GRASS("G", true), WATER("W", false), MOUNTAIN("M", false);

    public final String symbol;
    public final boolean isWalkable;

    TileType(String symbol, boolean isWalkable) {
        this.symbol = symbol;
        this.isWalkable = isWalkable;
    }
}



