package warehouse.service;

import java.io.FileWriter;
import java.util.List;
import warehouse.model.Bin;

public class ReportGenerator {

    public static void generate(List<Bin> bins) throws Exception {
        FileWriter writer = new FileWriter("packing_plan.txt");

        int index = 1;
        for (Bin bin : bins) {
            writer.write("Bin " + index++ +
                    " Utilization: " + bin.getUtilization() + "\n");
        }
        writer.close();
    }
}