package agency;

import observer.Observer;

public class StockBrokerAgency implements Observer {
    private String name;

    public StockBrokerAgency(String name) {
        this.name = name;
    }

    @Override
    public void update(String message, double newValue) {
        System.out.println(name + " received notification: " + message);
    }

    public String getName() {
        return name;
    }
}
