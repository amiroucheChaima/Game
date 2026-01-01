package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import map.GameMap;
import map.Tile;
import map.TileType;
import player.Player;
import Resources.ResourceType;

import units.Archer;
import units.Unit;
import units.Soldier;
import combat.CombatManager;

public class Main extends JFrame {
    private GameMap map;
    private Player player;
    private GamePanel gamePanel;
    private JLabel resLabel;
    
    // CORRECTION 1 : Utilisation des Generics <Unit> pour que l'Iterator fonctionne
    private List<Unit> enemies = new ArrayList<>();

    public Main() {
        map = new GameMap(15);
        player = new Player();
        
        // Initialisation de quelques ennemis
        enemies.add(new Soldier(5, 5));
        enemies.add(new Archer(8, 3));
        enemies.add(new Soldier(10, 10));

        setTitle("Strategy Game - Combat & Units");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // CORRECTION 2 (Ligne 42) : On remplace 'icons' par 'enemies'
        gamePanel = new GamePanel(map, player, enemies); 
        add(gamePanel, BorderLayout.CENTER);

        setupUserInterface();
        setupKeyboardControls();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        
        // Indispensable pour que le clavier réponde immédiatement
        this.setFocusable(true);
        this.requestFocusInWindow();
    }

    private void setupUserInterface() {
        JPanel uiPanel = new JPanel();
        uiPanel.setLayout(new BoxLayout(uiPanel, BoxLayout.Y_AXIS));
        uiPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        resLabel = new JLabel();
        updateResourcesText();
        resLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        resLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        uiPanel.add(resLabel);

        JPanel actionButtons = new JPanel();
        JButton btnTrain = new JButton("Entraîner Soldat (50 Or)");
        btnTrain.setFocusable(false);
        btnTrain.addActionListener(e -> {
            if (player.getResources().useResource(ResourceType.GOLD, 50)) {
                JOptionPane.showMessageDialog(this, "Nouveau soldat prêt au combat !");
            } else {
                JOptionPane.showMessageDialog(this, "Or insuffisant !");
            }
        });
        actionButtons.add(btnTrain);
        uiPanel.add(actionButtons);

        add(uiPanel, BorderLayout.SOUTH);
    }

    private void setupKeyboardControls() {
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch(e.getKeyCode()) {
                    case KeyEvent.VK_UP:    player.move(0, -1, map); break;
                    case KeyEvent.VK_DOWN:  player.move(0, 1, map); break;
                    case KeyEvent.VK_LEFT:  player.move(-1, 0, map); break;
                    case KeyEvent.VK_RIGHT: player.move(1, 0, map); break;
                }
                checkCombat(); 
                gamePanel.repaint();
            }
        });
    }

    private void checkCombat() {
        // L'itérateur fonctionne maintenant grâce au Typage <Unit> plus haut
        Iterator<Unit> it = enemies.iterator();
        while (it.hasNext()) {
            Unit enemy = it.next();
            if (player.getX() == enemy.getX() && player.getY() == enemy.getY()) {
                // Combat simple : un soldat virtuel attaque l'ennemi
                Soldier playerUnit = new Soldier(player.getX(), player.getY());
                CombatManager.fight(playerUnit, enemy);
                
                if (!enemy.isAlive()) {
                    JOptionPane.showMessageDialog(this, "Victoire ! " + enemy.getName() + " éliminé.");
                    it.remove(); 
                    player.getResources().addResource(ResourceType.GOLD, 20); 
                    updateResourcesText();
                } else {
                    JOptionPane.showMessageDialog(this, "Combat ! PV restants de l'ennemi : " + enemy.getHp());
                }
            }
        }
    }

    public void updateResourcesText() {
        resLabel.setText("OR : " + player.getResources().getAmount(ResourceType.GOLD) + 
                         " | BOIS : " + player.getResources().getAmount(ResourceType.WOOD));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}