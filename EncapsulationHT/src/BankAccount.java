public class BankAccount {
    private String ownerName;
    private String accountNumber;
    private Double balanceAmount;

    public BankAccount(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balanceAmount = 0.0;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Double getBalanceAmount() {
        return balanceAmount;
    }

    public void setOwnerName(String ownerName) {
        if(ownerName == null || ownerName.isBlank()){
            System.out.println("Invalid name format!");
        }
        else {
            this.ownerName = ownerName;
        }
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void deposit(double amount){
        if(amount <= 0) System.out.println("ERROR! Invalid amount");
        else {
            balanceAmount += amount;
            System.out.println("balance: " + balanceAmount);
        }
    }

    public void showInfo() {
        System.out.println("BankAccount{" +
                "ownerName='" + ownerName + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", balanceAmount=" + balanceAmount +
                '}');
    }

    public  void withdraw(double amount){
        if(amount > balanceAmount) {
            System.out.println("ERROR! Not enough balance!\n Your balance: " + balanceAmount);
        }

        else{
            balanceAmount -= amount;
            System.out.println("balance: " + balanceAmount);
        }


    }
}
