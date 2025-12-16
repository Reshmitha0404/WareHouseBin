package warehouse.app;

import warehouse.model.Item;
import warehouse.model.Bin;
import warehouse.strategy.PackingStrategy;
import warehouse.strategy.FirstFitStrategy;
import warehouse.service.CSVReader;
import warehouse.service.ReportGenerator;

import java.util.List;
import java.util.ArrayList;

public class MainCLI {

    public static void main(String[] args) throws Exception {

        List<Item> items = CSVReader.readItems("items.csv");
        List<Bin> bins = new ArrayList<>();

        PackingStrategy strategy = new FirstFitStrategy();

        
        for (Item item : items) {
            strategy.pack(item, bins);
        }

        ReportGenerator.generate(bins);
        System.out.println("Packing completed successfully.");
    }


}