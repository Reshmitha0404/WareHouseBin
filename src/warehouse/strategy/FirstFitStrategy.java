package warehouse.strategy;

import warehouse.model.Bin;
import warehouse.model.Item;
import java.util.List;

public class FirstFitStrategy implements PackingStrategy {

    public void pack(Item item, List<Bin> bins) {

        System.out.println("Packing item: " + item.getName()
                + " (weight: " + item.getWeight() + ")");

        for (Bin bin : bins) {
            if (bin.canFit(item)) {
                System.out.println("→ Placed in existing bin");
                bin.addItem(item);
                return; // stop after first fit
            }
        }

        // No bin could fit → create new bin
        System.out.println("→ No bin fits. Creating new bin");

        Bin newBin = new Bin(100);
        newBin.addItem(item);
        bins.add(newBin);
    }
}