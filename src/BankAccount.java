import java.util.ArrayList;

public class BankAccount {
    private static ArrayList<User> users = new ArrayList<>();

    public void addUser(User user){
        users.add(user);
    }

    public void allUsers(){
        if(users.isEmpty()){
            System.out.println("No Users");
            return;
        }

        int i = 0;
        System.out.println("Name - 0.00");
        for (User user : users) {
            System.out.println((i+1) + ". " + user.showAccountInfo());
        }
    }
}
