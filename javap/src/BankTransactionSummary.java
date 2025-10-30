import java.util.Scanner;

class BankTransactionSummary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of transactions: ");
        int n = sc.nextInt();
        
        // 2D Array: columns = Date, Type (Deposit/Withdrawal), Amount
        String[][] transactions = new String[n][3];
        sc.nextLine();
        
        System.out.println("Enter transaction details:");
        for (int i = 0; i < n; i++) {
            System.out.print("Date " + (i + 1) + ": ");
            transactions[i][0] = sc.nextLine();
            System.out.print("Type (D/W): ");
            transactions[i][1] = sc.nextLine();
            System.out.print("Amount: ");
            transactions[i][2] = sc.nextLine();
        }
        
        double deposits = 0, withdrawals = 0;
        
        for (int i = 0; i < n; i++) {
            double amount = Double.parseDouble(transactions[i][2]);
            if (transactions[i][1].equalsIgnoreCase("D")) {
                deposits += amount;
            } else {
                withdrawals += amount;
            }
        }
        
        double balance = deposits - withdrawals;
        
        System.out.println("\n========== PROJECT 9: Bank Transaction Summary ==========");
        System.out.println("Transaction History:");
        for (int i = 0; i < n; i++) {
            System.out.printf("Date: %s, Type: %s, Amount: %s%n", transactions[i][0], transactions[i][1], transactions[i][2]);
        }
        System.out.println("\nTotal Deposits: $" + deposits);
        System.out.println("Total Withdrawals: $" + withdrawals);
        System.out.println("Current Balance: $" + balance);
        System.out.println();
        sc.close();
    }
}