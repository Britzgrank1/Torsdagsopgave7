package Supermarket;

import java.util.Map;

public class Kasseapparat {


    private Map<String, Vare> alleVarer;
    private Map<String, Vare> tilbudsVarer;

    public Kasseapparat(Map<String, Vare> alleVarer, Map<String, Vare> tilbudsVarer) {
        this.alleVarer = alleVarer;
        this.tilbudsVarer = tilbudsVarer;
    }
}
