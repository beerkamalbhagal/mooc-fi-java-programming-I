
public class YourFirstBankTransfer {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        // write your program here
        Account matthews_Account = new Account("Matthews account", 1000);
        Account my_Account = new Account("My account", 0);
        matthews_Account.withdrawal(100);
        my_Account.deposit(100);
        System.out.println(matthews_Account);
        System.out.println(my_Account);
    }
}
