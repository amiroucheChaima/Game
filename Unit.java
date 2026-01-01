package units;

import Resources.ResourceType;
import java.util.Map;
import java.util.HashMap;

public abstract class Unit {
    protected String name;
    protected int hp;
    protected int attack;
    protected int defense;
    protected int x, y;
    protected Map<ResourceType, Integer> cost = new HashMap<>();

    public Unit(String name, int hp, int attack, int defense, int x, int y) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.x = x;
        this.y = y;
    }

    public void receiveDamage(int damage) {
        int effectiveDamage = Math.max(0, damage - this.defense);
        this.hp -= effectiveDamage;
    }

    public boolean isAlive() { return hp > 0; }
    
    // Getters
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
    public int getX() { return x; }
    public int getY() { return y; }
}
