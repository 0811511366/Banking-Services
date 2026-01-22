import java.util.Scanner;

public class BankingApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance=0.00;
        int choice=0;

        double[] transactions = new double[5];
        int historyIndex=0;

        System.out.println("Welcome to java consolidated Banking App");

        do {
            System.out.println("\n===Main Menu===");
            System.out.println("1. Check Balance ");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.println("Enter your choice");

            if (sc.hasNextInt()){
                choice = sc.nextInt();
            }else{
                System.out.println("Invalid input. Please enter a number.");
                sc.next();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Your balance is : $ "+ balance);
                    break;
                case 2:
                    System.out.println("Enter the amount to deposit: $ ");
                    double depositAmount = sc.nextDouble();
                    balance += depositAmount;
                    transactions[historyIndex++] = depositAmount;
                    System.out.println("Deposit of $ " + depositAmount + " successful.Your new balance is: $ "+ balance);
                    break;
                case 3:
                    System.out.println("Enter the amount to withdraw: $ ");
                    double withdrawAmount = sc.nextDouble();
                    if (withdrawAmount <= balance) {
                        balance -= withdrawAmount;
                        transactions[historyIndex++] = -withdrawAmount;
                        System.out.println("Withdrawal of $ " + withdrawAmount + "successfull.your new blance id : $ "+ balance );
                    } else {
                        System.out.println("Insufficient funds. your balance is: $" + balance);
                    }
                    break;
                case 4:
                    System.out.println("===Transaction History===");
                    boolean hasHistory = false;
                    for (int i = 0; i < transactions.length; i++) {
                        if (transactions[i] != 0) {
                            System.out.println("Transaction " + (i + 1) + ": ");
                            if (transactions[i] > 0) {
                                System.out.println("Deposited $ " + transactions[i]);
                            } else {
                                System.out.println("Withdraw $ " + Math.abs(transactions[i]));
                            }
                            hasHistory = true;
                        }
                    }

                    if (!hasHistory) {
                        System.out.println("No transactions yet.");
                    }
                    break;
                case 5:
                    System.out.println("thank you for using java consolidated Banking App. Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. please try again.");

            }
        }  while (choice!=5);
    }

}