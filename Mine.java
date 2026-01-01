package buildings;

import Resources.ResourceManager;
import Resources.ResourceType;

public class Mine extends Building {
    public Mine() { super("Gold Mine", ResourceType.WOOD, 50); }
    @Override
    public void produce(ResourceManager rm) { rm.addResource(ResourceType.GOLD, 10); }
}
