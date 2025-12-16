package warehouse.strategy;

import java.util.List;
import warehouse.model.Bin;
import warehouse.model.Item;

public interface PackingStrategy {
    void pack(Item item, List<Bin> bins);
}