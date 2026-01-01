package buildings;


import Resources.ResourceType;
import Resources.ResourceManager;

public abstract class Building {
    protected String name;
    protected ResourceType costType;
    protected int costAmount;

    public Building(String name, ResourceType costType, int costAmount) {
        this.name = name;
        this.costType = costType;
        this.costAmount = costAmount;
    }

    public abstract void produce(ResourceManager rm);
    public ResourceType getCostType() { return costType; }
    public int getCostAmount() { return costAmount; }
}

