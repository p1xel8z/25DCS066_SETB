package kitchen.model;

public abstract class Counter implements Runnable {
    private final String name;
    private final String[] items;
    private final DaySales sales;
    private int bills;
    private int rejected;
    private int amount;

    public Counter(String name, String[] items, DaySales sales) {
        this.name = name;
        this.items = items;
        this.sales = sales;
    }

    public abstract int extraCharge();

    @Override
    public void run() {
        for (String item : items) {
            int price;
            try {
                price = Menu.price(item) + extraCharge();
            } catch (ItemUnavailableException exception) {
                rejected++;
                System.out.println(name + " rejected: " + exception.getMessage());
                continue;
            }

            try {
                Thread.sleep(50);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                break;
            }

            int billNumber = sales.issueBill(price);
            bills++;
            amount += price;
            System.out.println(String.format("B%02d %s %s Rs. %d",
                    billNumber, name, item, price));
        }
    }

    public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}
