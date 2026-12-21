public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    String name = "Ravi";
    String accountNumber = "123456789";
    double openingBalance = 5000;
    BankAccount account =
        new BankAccount(name, accountNumber, openingBalance);
    int choice;
    do {
        System.out.println("\n1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Display account");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
        choice = scanner.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Enter deposit amount: ");
                account.deposit(scanner.nextDouble());
                break;
            case 2:
                System.out.print("Enter withdrawal amount: ");
                account.withdraw(scanner.nextDouble());
                break;
            case 3:
                account.displayDetails();
                break;
            case 4:
                System.out.println("Thank you!");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    } while (choice != 4);
    scanner.close();
}