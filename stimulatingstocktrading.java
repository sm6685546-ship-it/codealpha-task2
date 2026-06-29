import java.util.*;

class StockTrading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = 10000.0;
        int shares = 0;
        double stockPrice = 100.0;

        while (true) {
            System.out.println("\n--- Stock Trading Menu ---");
            System.out.println("1. View Stock Price");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Stock Price: ₹" + stockPrice);
                    break;

                case 2:
                    System.out.print("Enter number of shares to buy: ");
                    int buy = sc.nextInt();

                    double cost = buy * stockPrice;

                    if (cost <= balance) {
                        balance -= cost;
                        shares += buy;
                        System.out.println("Purchased successfully!");
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 3:
                    System.out.print("Enter number of shares to sell: ");
                    int sell = sc.nextInt();

                    if (sell <= shares) {
                        balance += sell * stockPrice;
                        shares -= sell;
                        System.out.println("Sold successfully!");
                    } else {
                        System.out.println("Not enough shares!");
                    }
                    break;

                case 4:
                    System.out.println("Balance: ₹" + balance);
                    System.out.println("Shares Owned: " + shares);
                    System.out.println("Portfolio Value: ₹" +
                            (balance + shares * stockPrice));
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}