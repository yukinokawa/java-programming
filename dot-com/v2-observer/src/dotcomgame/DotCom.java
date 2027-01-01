
package dotcomgame;

import dotcomobservers.Observable;
import java.util.*;

public class DotCom extends Observable {
    protected ArrayList<String> locationCells;
    private String name;
    protected int org_size;

    public void setLocationCells(ArrayList<String> loc){
        locationCells = (ArrayList<String>)loc.clone();
        org_size = locationCells.size();
    }

    public int org_Size(){
        return org_size;
    }

    public int get_Size(){
        return locationCells.size();
    }

    public void setName(String n){
        name = n;
    }

    public String getName() {
        return name;
    }

    public String checkYourself(String userInput){
        String result = "miss";
        int index = locationCells.indexOf(userInput);

        if(index >= 0){
            locationCells.remove(index);
            if(locationCells.isEmpty()){
                result = "kill";
                System.out.println("You sunk " + name + " : ( ");
            }
            else
                result = "hit";
            this.notifyObservers();
        }
        return result;
    }

    public ArrayList<String> getState() {
        return (ArrayList<String>)locationCells.clone();
    }
}
