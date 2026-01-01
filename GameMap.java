package map;

public class GameMap {
    private Tile[][] grid;
    private int size;

    public GameMap(int size) {
        this.size = size;
        grid = new Tile[size][size];
        generateMap();
    }

    private void generateMap() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                // Génération simple : bordures en montagne, quelques points d'eau
                if (i == 0 || i == size - 1 || j == 0 || j == size - 1) grid[i][j] = new Tile(TileType.MOUNTAIN);
                else if (Math.random() < 0.1) grid[i][j] = new Tile(TileType.WATER);
                else grid[i][j] = new Tile(TileType.GRASS);
            }
        }
    }

    public boolean isValidMove(int x, int y) {
        return x >= 0 && x < size && y >= 0 && y < size && grid[y][x].isAccessible();
    }

    public Tile getTile(int x, int y) { return grid[y][x]; }
    public int getSize() { return size; }
}