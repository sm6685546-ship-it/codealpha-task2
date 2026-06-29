import java.util.*;

public class StockTradingPlatform {

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    static String[] stockNames = {"TCS", "Infosys", "Wipro"};
    static double[] stockPrices = {3500, 1500, 450};
    static int[] sharesOwned = {0, 0, 0};

    static double balance = 100000;

    static ArrayList<String> transactionHistory = new ArrayList<>();
    static ArrayList<Double> portfolioHistory = new ArrayList<>();

    public static void displayMarketData() {
        System.out.println("\n===== MARKET DATA =====");
        for (int i = 0; i < stockNames.length; i++) {
            System.out.println((i + 1) + ". " +
                    stockNames[i] +
                    " - ₹" + stockPrices[i]);
        }
    }

    public static void buyStock() {
        displayMarketData();

        System.out.print("Select stock number: ");
        int choice = sc.nextInt() - 1;

        if (choice < 0 || choice >= stockNames.length) {
            System.out.println("Invalid stock!");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        double cost = quantity * stockPrices[choice];

        if (cost <= balance) {
            balance -= cost;
            sharesOwned[choice] += quantity;

            transactionHistory.add(
                    "Bought " + quantity + " shares of "
                            + stockNames[choice]
                            + " for ₹" + cost);

            System.out.println("Stock purchased successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }

        recordPortfolioValue();
    }

    public static void sellStock() {
        displayMarketData();

        System.out.print("Select stock number: ");
        int choice = sc.nextInt() - 1;

        if (choice < 0 || choice >= stockNames.length) {
            System.out.println("Invalid stock!");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= sharesOwned[choice]) {

            double amount = quantity * stockPrices[choice];

            balance += amount;
            sharesOwned[choice] -= quantity;

            transactionHistory.add(
                    "Sold " + quantity + " shares of "
                            + stockNames[choice]
                            + " for ₹" + amount);

            System.out.println("Stock sold successfully.");

        } else {
            System.out.println("Not enough shares.");
        }

        recordPortfolioValue();
    }

    public static void viewPortfolio() {

        System.out.println("\n===== PORTFOLIO =====");
        System.out.println("Available Balance: ₹" + balance);

        double totalValue = balance;

        for (int i = 0; i < stockNames.length; i++) {

            double value = sharesOwned[i] * stockPrices[i];

            System.out.println(
                    stockNames[i]
                            + " Shares: "
                            + sharesOwned[i]
                            + " | Value: ₹"
                            + value);

            totalValue += value;
        }

        System.out.println("Total Portfolio Value: ₹" + totalValue);
    }

    public static void viewPerformance() {

        System.out.println("\n===== PERFORMANCE =====");

        if (portfolioHistory.size() == 0) {
            System.out.println("No data available.");
            return;
        }

        for (int i = 0; i < portfolioHistory.size(); i++) {
            System.out.println("Record "
                    + (i + 1)
                    + " : ₹"
                    + portfolioHistory.get(i));
        }

        double initial = portfolioHistory.get(0);
        double current = portfolioHistory.get(portfolioHistory.size() - 1);

        System.out.println("\nInitial Value : ₹" + initial);
        System.out.println("Current Value : ₹" + current);
        System.out.println("Profit/Loss   : ₹" + (current - initial));
    }

    public static void viewTransactions() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }

    public static void updateMarketPrices() {

        for (int i = 0; i < stockPrices.length; i++) {

            double change =
                    (random.nextDouble() * 10) - 5;

            stockPrices[i] += stockPrices[i] * (change / 100);

            if (stockPrices[i] < 1) {
                stockPrices[i] = 1;
            }
        }
    }

    public static void recordPortfolioValue() {

        double total = balance;

        for (int i = 0; i < stockNames.length; i++) {
            total += sharesOwned[i] * stockPrices[i];
        }

        portfolioHistory.add(total);
    }

    public static void main(String[] args) {

        recordPortfolioValue();

        while (true) {

            System.out.println("\n==============================");
            System.out.println(" STOCK TRADING PLATFORM ");
            System.out.println("==============================");
            System.out.println("1. Display Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Portfolio Performance");
            System.out.println("6. Transaction History");
            System.out.println("7. Simulate Market Update");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayMarketData();
                    break;

                case 2:
                    buyStock();
                    break;

                case 3:
                    sellStock();
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    viewPerformance();
                    break;

                case 6:
                    viewTransactions();
                    break;

                case 7:
                    updateMarketPrices();
                    System.out.println("Market prices updated.");
                    recordPortfolioValue();
                    break;

                case 8:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}