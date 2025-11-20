import Supermarket.Loader;
import Supermarket.Vare;

import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Map<String, Vare> allevarer = Loader.loadCSV("src/Data/varer.csv");
        Map<String, Vare> tilbudsvarer = Loader.loadCSV("src/Data/tilbud.csv");

        System.out.println("Indlæst varer: " + allevarer.size());
        System.out.println("Indlæst tilbud: " + tilbudsvarer.size());

    }
}
