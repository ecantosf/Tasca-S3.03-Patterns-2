import agency.StockBrokerAgency;
import subject.StockAgent;

public class Main {
    public static void main(String[] args) {
        StockAgent agent = new StockAgent();

        StockBrokerAgency alpha = new StockBrokerAgency("Alpha Brokers");
        StockBrokerAgency zenith = new StockBrokerAgency("Zenith Investments");

        agent.addObserver(alpha);
        agent.addObserver(zenith);

        agent.stockMarketUp(150.75);
        agent.stockMarketDown(145.50);
    }
}
