import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        BankAccount bank = new BankAccount();
        User user = new User();
        Scanner scan = new Scanner(System.in);
        int choice;

        do{
            System.out.println("=== Users ====");
            bank.allUsers();
            System.out.println("");

            showMenu();
            System.out.println("Enter your choice: ");
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    user = createAccount(scan);

                    user.createAccount();

                    System.out.println("Account created successfully!");
                    break;
                case 2:
                    if (hasUser(user)) {
                        System.out.println("Create account first");
                        break;
                    } 
                    System.out.print("Enter deposit amount: ");
                        double deposit = scan.nextInt();
                        scan.nextLine();
                        user.deposit(deposit);
                        System.out.println("Added successfully!");
                    break;
                case 3:
                    if (hasUser(user)) {
                        System.out.println("Create account first");
                        break;
                    } 
                        System.out.print("Enter Withdraw amount: ");
                        double withdraw = scan.nextInt();
                        scan.nextLine();
                        user.withdraw(withdraw);
                        System.out.println("Deducted successfully!");
                    
                    break;
                case 4:
                    if (hasUser(user)) {
                        System.out.println("Create account first");
                        break;
                    } 
                        System.out.println(user.showAccountInfo());
                    break;
                case 5:
                    // Exit the program
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Please select 1-5.");

            }
        }while(choice != 5);
    }

    public static User createAccount(Scanner scan){
        System.out.print("\nEnter account number: ");
        String accNum = scan.nextLine();

        System.out.print("Enter account holder name: ");
        String accHolder = scan.nextLine();

        return new User(accNum, accHolder);
    }

    public static void showMenu() {
        System.out.println("===== BANK MENU =====");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Show Account Info");
        System.out.println("5. Exit");
    }

    public static boolean hasUser(User user){
        return user.getAccountNumber().isEmpty();
    }
}