package Kitchen.model;

public class DaySales {

    private int bCount = 0;
    private int total = 0;

    public synchronized int issueBill(int amount) {

        bCount++;
        total = total + amount;

        return billCount;
    }

    public synchronized int getBillCount() {
        return bCount;
    }

    public synchronized int getTotal() {
        return total;
    }
}