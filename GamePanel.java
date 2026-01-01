package main;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import map.GameMap;
import map.Tile;
import map.TileType;
import player.Player;
import units.Unit;

public class GamePanel extends JPanel {
    private GameMap map;
    private Player player;
    // CORRECTION : Spécifier <Unit> pour permettre l'accès aux méthodes de l'unité
    private List<Unit> enemies;

    public GamePanel(GameMap map, Player player, List<Unit> enemies) {
        this.map = map;
        this.player = player;
        this.enemies = enemies;
        this.setPreferredSize(new Dimension(600, 600));
        this.setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (map == null) return; // Sécurité

        int gridSize = map.getSize();
        int tileSize = getWidth() / gridSize;

        // 1. Dessin du terrain
        for (int y = 0; y < gridSize; y++) {
            for (int x = 0; x < gridSize; x++) {
                Tile tile = map.getTile(x, y);
                if (tile.getType() == TileType.GRASS) g.setColor(new Color(46, 139, 87));
                else if (tile.getType() == TileType.WATER) g.setColor(new Color(0, 191, 255));
                else g.setColor(new Color(105, 105, 105)); // Mountain
                
                g.fillRect(x * tileSize, y * tileSize, tileSize, tileSize);
                g.setColor(new Color(0, 0, 0, 40));
                g.drawRect(x * tileSize, y * tileSize, tileSize, tileSize);
            }
        }

        // 2. Dessin des ENNEMIS (Carrés orange)
        // La ligne 54 fonctionne maintenant grâce à List<Unit>
        g.setColor(Color.ORANGE);
        for (Unit enemy : enemies) {
            if (enemy.isAlive()) {
                int margin = tileSize / 5;
                g.fillRect(enemy.getX() * tileSize + margin, 
                           enemy.getY() * tileSize + margin, 
                           tileSize - (margin * 2), tileSize - (margin * 2));
            }
        }

        // 3. Dessin du JOUEUR (Cercle rouge)
        g.setColor(Color.RED);
        int pMargin = tileSize / 4;
        int pSize = tileSize / 2;
        g.fillOval(player.getX() * tileSize + pMargin, 
                   player.getY() * tileSize + pMargin, 
                   pSize, pSize);
        
        g.setColor(Color.WHITE);
        g.drawOval(player.getX() * tileSize + pMargin, 
                   player.getY() * tileSize + pMargin, 
                   pSize, pSize);
    }
}