import java.util.*;

class StockTrading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] stocks = {"TCS", "Infosys", "Wipro"};
        double[] prices = {3500, 1500, 450};
        int[] holdings = {0, 0, 0};

        double balance = 10000;

        while (true) {
            System.out.println("\n===== STOCK MARKET =====");
            System.out.println("1. Display Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");
                    for (int i = 0; i < stocks.length; i++) {
                        System.out.println((i + 1) + ". " +
                                stocks[i] + " - ₹" + prices[i]);
                    }
                    break;

                case 2:
                    System.out.println("\nSelect Stock:");
                    for (int i = 0; i < stocks.length; i++) {
                        System.out.println((i + 1) + ". " + stocks[i]);
                    }

                    int buyStock = sc.nextInt() - 1;

                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    double buyCost = prices[buyStock] * buyQty;

                    if (buyCost <= balance) {
                        balance -= buyCost;
                        holdings[buyStock] += buyQty;
                        System.out.println("Bought " + buyQty +
                                " shares of " + stocks[buyStock]);
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;

                case 3:
                    System.out.println("\nSelect Stock:");
                    for (int i = 0; i < stocks.length; i++) {
                        System.out.println((i + 1) + ". " + stocks[i]);
                    }

                    int sellStock = sc.nextInt() - 1;

                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    if (sellQty <= holdings[sellStock]) {
                        holdings[sellStock] -= sellQty;
                        balance += sellQty * prices[sellStock];

                        System.out.println("Sold " + sellQty +
                                " shares of " + stocks[sellStock]);
                    } else {
                        System.out.println("Not enough shares!");
                    }
                    break;

                case 4:
                    System.out.println("\n===== PORTFOLIO =====");
                    System.out.println("Balance: ₹" + balance);

                    for (int i = 0; i < stocks.length; i++) {
                        System.out.println(stocks[i] +
                                " Shares: " + holdings[i]);
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}