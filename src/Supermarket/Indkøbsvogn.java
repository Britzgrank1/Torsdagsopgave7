package Supermarket;

import java.util.ArrayList;

public class Indkøbsvogn {
    private ArrayList<String> vareID = new ArrayList<>();

    public void add(String id){
        vareID.add(id);
    }
    public ArrayList<String> getVareID(){
        return vareID;

    }
}
