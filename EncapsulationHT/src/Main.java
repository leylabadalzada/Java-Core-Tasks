//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    BankAccount account = new BankAccount("22131231312", "Leyla Badalzada");
    account.showInfo();

    account.setOwnerName("jale");
    account.showInfo();

    account.deposit(12.0);
    account.deposit(10.0);
    account.withdraw(3.0);

    System.out.println(account.getOwnerName());
    System.out.println(account.getAccountNumber());
    System.out.println(account.getBalanceAmount());
    }
}