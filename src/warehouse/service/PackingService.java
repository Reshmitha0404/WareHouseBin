package warehouse.service;

import java.util.List;
import warehouse.model.Item;
import warehouse.model.Bin;
import warehouse.strategy.PackingStrategy;

public class PackingService {

    private PackingStrategy strategy;

    public PackingService(PackingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PackingStrategy strategy) {
        this.strategy = strategy;
    }

    // ✅ LOOP ITEMS HERE
    public void pack(List<Item> items, List<Bin> bins) {
        if (strategy == null) {
            throw new IllegalStateException("Packing strategy not set");
        }

        for (Item item : items) {
            strategy.pack(item, bins);
        }
    }
}