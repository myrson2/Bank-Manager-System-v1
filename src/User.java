public class User {
    private static BankAccount bankAccount = new BankAccount();

    private String accountNumber;
    private String accountHolder;
    private double balance;

    public User(String accountNumber, String accountHolder){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = getBalance();
    }

    public User(){
        this("", "");
    }

    public void createAccount(){
        bankAccount.addUser(this);
    }

    public void deposit(double amount){
        if(amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    public void withdraw(double amount){
        if(!(amount <= 0)) {
            balance -= amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    public double getBalance(){
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String showAccountInfo(){
        return String.format("Account %s: %s ---> Balance: %.2f", accountNumber, accountHolder, balance);
    }
}
