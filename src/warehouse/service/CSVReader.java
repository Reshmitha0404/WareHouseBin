package warehouse.service;

import warehouse.model.Item;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {

    public static List<Item> readItems(String filePath) throws Exception {
        List<Item> items = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;

        while ((line = br.readLine()) != null) {

            // Ignore empty lines
            if (line.trim().isEmpty()) {
                continue;
            }

            String[] parts = line.split(",");

            // Ignore invalid lines
            if (parts.length < 2) {
                System.out.println("Skipping invalid line: " + line);
                continue;
            }

            String name = parts[0].trim();
            int weight;

            try {
                weight = Integer.parseInt(parts[1].trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid weight, skipping line: " + line);
                continue;
            }

            items.add(new Item(name, weight));
        }

        br.close();
        return items;
    }
}