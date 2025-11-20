package Supermarket;

import Util.FileIO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Loader {
    public static Map<String, Vare> loadCSV(String path) {
        FileIO file = new FileIO();

        ArrayList<String> lines = file.readData(path);
        Map<String, Vare> varer = new HashMap<>();

        for (String line : lines) {
            String[] d = line.split(";");

            String id = d[0];
            String name = d[1];
            String priceDate = d[2];
            float price = Float.parseFloat(d[3]);
            boolean isBudgetBrand = Boolean.parseBoolean(d[4]);
            float quantity = Float.parseFloat(d[5]);
            String unit = d[6];
            boolean isWeighted = Boolean.parseBoolean(d[7]);
            boolean isBio = Boolean.parseBoolean(d[8]);
            boolean isAvailable = Boolean.parseBoolean(d[9]);

            Vare v = new Vare(id, name, priceDate, price, isBudgetBrand,
                    quantity, unit, isWeighted, isBio, isAvailable);

            varer.put(id, v);
        }

        return varer;
    }
}
