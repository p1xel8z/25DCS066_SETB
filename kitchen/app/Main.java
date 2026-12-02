package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        DaySales sales = new DaySales();
        String[] DineInItems = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] OnlineItems = {"Soup", "Pasta", "Burger", "Pizza"};
        

        Counter[] counters = {
            new DineInCounter(DineInItems, sales),
            new OnlineCounter(OnlineItems, sales)
        };

        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        int rejected = 0;
        System.out.println("---- Day summary ----");
        for (Counter counter : counters) {
            rejected += counter.getRejected();
            System.out.println(counter.getName() + ": "
                    + counter.getBills() + " bill(s), "
                    + counter.getRejected() + " rejected, Rs. "
                    + counter.getAmount());
        }
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + rejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
