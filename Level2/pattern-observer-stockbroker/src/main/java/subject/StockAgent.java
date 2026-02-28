package subject;

import observer.Observer;
import java.util.ArrayList;
import java.util.List;

public class StockAgent {
    private List<Observer> observers = new ArrayList<>();
    private double currentValue;

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    private void notifyObservers(String trend, double newValue) {
        String message = "Stock market went " + trend + " to " + newValue;
        for (Observer obs : observers) {
            obs.update(message, newValue);
        }
    }

    public void stockMarketUp(double newValue) {
        this.currentValue = newValue;
        notifyObservers("UP", newValue);
    }

    public void stockMarketDown(double newValue) {
        this.currentValue = newValue;
        notifyObservers("DOWN", newValue);
    }

    public double getCurrentValue() {
        return currentValue;
    }

    // 🔹 NOU MÈTODE AFEGIT per als tests
    public int getObserverCount() {
        return observers.size();
    }
}