package dotcomobservers;

import java.util.ArrayList;

abstract public class Observable {
    private ArrayList<Observer> observers = new ArrayList<Observer>();

    public void attach(Observer o){
        observers.add(o);
    }

    public void detach(Observer o){ // 수정: 메서드 이름 오타 수정(dettach)
        observers.remove(o);
    }

    public void notifyObservers(){
        for(Observer o : observers){
            o.update();
        }
    }
}
