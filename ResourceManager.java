package Resources;

import java.util.HashMap;
import java.util.Map;

import java.util.*;

public class ResourceManager {
    private Map<ResourceType, Integer> resources = new HashMap<>();

    public ResourceManager() {
        for (ResourceType type : ResourceType.values()) {
            resources.put(type, 100); // Capital de départ
        }
    }

    public void addResource(ResourceType type, int amount) {
        resources.put(type, resources.get(type) + amount);
    }

    public boolean hasEnough(ResourceType type, int amount) {
        return resources.get(type) >= amount;
    }

    public boolean useResource(ResourceType type, int amount) {
        if (hasEnough(type, amount)) {
            resources.put(type, resources.get(type) - amount);
            return true;
        }
        return false;
    }

    public int getAmount(ResourceType type) { return resources.get(type); }
}