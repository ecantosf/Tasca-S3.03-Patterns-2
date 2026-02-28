import agency.StockBrokerAgency;
import observer.Observer;
import subject.StockAgent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class StockAgentTest {

    private StockAgent agent;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outContent));
        agent = new StockAgent();
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    public void testObserverSubscription() {
        Observer alpha = new StockBrokerAgency("Alpha Brokers");
        Observer zenith = new StockBrokerAgency("Zenith Investments");

        assertEquals(0, agent.getObserverCount(), "Initially there should be no observers");

        agent.addObserver(alpha);
        assertEquals(1, agent.getObserverCount(), "After adding Alpha, there should be 1 observer");

        agent.addObserver(zenith);
        assertEquals(2, agent.getObserverCount(), "After adding Zenith, there should be 2 observers");

        agent.removeObserver(alpha);
        assertEquals(1, agent.getObserverCount(), "After removing Alpha, there should be 1 observer");
    }

    @Test
    public void testStockMarketUp() {
        Observer alpha = new StockBrokerAgency("Alpha Brokers");
        Observer zenith = new StockBrokerAgency("Zenith Investments");

        agent.addObserver(alpha);
        agent.addObserver(zenith);

        agent.stockMarketUp(150.75);

        String output = outContent.toString();

        assertTrue(output.contains("Alpha Brokers"), "Alpha Brokers should receive the notification");
        assertTrue(output.contains("Zenith Investments"), "Zenith Investments should receive the notification");
        assertTrue(output.contains("UP"), "Should indicate that the stock market went UP");
        assertTrue(output.contains("150.75"), "Should display the value 150.75");

        System.out.println("Stock market up test passed successfully");
    }

    @Test
    public void testStockMarketDown() {
        Observer alpha = new StockBrokerAgency("Alpha Brokers");
        Observer zenith = new StockBrokerAgency("Zenith Investments");

        agent.addObserver(alpha);
        agent.addObserver(zenith);

        outContent.reset();

        agent.stockMarketDown(145.50);

        String output = outContent.toString();

        assertTrue(output.contains("Alpha Brokers"), "Alpha Brokers should receive the notification");
        assertTrue(output.contains("Zenith Investments"), "Zenith Investments should receive the notification");
        assertTrue(output.contains("DOWN"), "Should indicate that the stock market went DOWN");
        assertTrue(output.contains("145.5"), "Should display the value 145.50");

        System.out.println("Stock market down test passed successfully");
    }

    @Test
    public void testUnsubscribedObserversDoNotReceiveNotifications() {
        Observer alpha = new StockBrokerAgency("Alpha Brokers");
        Observer zenith = new StockBrokerAgency("Zenith Investments");

        agent.addObserver(alpha);

        outContent.reset();

        agent.stockMarketUp(150.75);

        String output = outContent.toString();

        assertTrue(output.contains("Alpha Brokers"), "Alpha Brokers should receive the notification");
        assertFalse(output.contains("Zenith Investments"),
                "Zenith Investments should NOT receive the notification (not subscribed)");

        System.out.println("Unsubscribed observers test passed successfully");
    }

    @Test
    public void testStockValueChange() {
        assertEquals(0.0, agent.getCurrentValue(), "Initial value should be 0");

        agent.stockMarketUp(150.75);
        assertEquals(150.75, agent.getCurrentValue(), "Value should be 150.75 after going up");

        agent.stockMarketDown(145.50);
        assertEquals(145.50, agent.getCurrentValue(), "Value should be 145.50 after going down");

        System.out.println("Stock value change test passed successfully");
    }
}