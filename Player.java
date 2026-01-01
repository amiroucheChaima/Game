package player;


import map.GameMap;
import Resources.ResourceManager;

public class Player {
    private int x = 1, y = 1;
    private ResourceManager resources;

    public Player() {
        this.resources = new ResourceManager();
    }

    public void move(int dx, int dy, GameMap map) {
        if (map.isValidMove(x + dx, y + dy)) {
            x += dx;
            y += dy;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public ResourceManager getResources() { return resources; }
}
