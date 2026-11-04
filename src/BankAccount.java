public class BankAccount {
    private int accountId;
    private String ownerName;
    private double balance;
    private boolean isActive;
    private static int nextId = 1000;
    private static int totalAccounts = 0;

    BankAccount(String ownerName){
        this.ownerName = ownerName;
        this.balance = 0;
        this.isActive = true;
        this.accountId = nextId++;
        totalAccounts++;
    }
    BankAccount(String ownerName, double initialBalance){
        this.ownerName = ownerName;
        if(initialBalance < 0){
            this.balance = 0;
        }
        else{
            this.balance = initialBalance;
        }
        this.isActive = true;
        this.accountId = nextId++;
        totalAccounts++;
    }

    public static boolean isValidAmount(double amount){
        if(amount > 0){
            return true;
        }
        return false;
    }

    public boolean deposit(double amount){
        if(!this.isActive || !isValidAmount(amount)){
            return false;
        }
        this.balance += amount;
        return true;
    }

    public boolean withdraw(double amount){
        if(!this.isActive || !isValidAmount(amount) || amount > this.balance ){
            return false;
        }
        this.balance -= amount;
        return true;
    }

    public boolean transferTo(BankAccount destination, double amount){
        if( destination == null||!this.isActive || !destination.isActive || !isValidAmount(amount) || this == destination || this.balance < amount){
            return false;
        }
        this.balance -= amount;
        destination.balance += amount;
        return true;
    }

    public boolean closeAccount(){
        if(this.isActive && this.balance == 0){
            this.isActive = false;
            return true;
        }
        return false;
    }

    public String getAccountInfo(){
        return "account id:" + this.accountId + " owner name: " + this.ownerName + " balance " + this.balance + " state: " + this.isActive;
    }

    public static int getTotalAccounts(){
        return totalAccounts;
    }

    public static int getNextAccountId(){
        return nextId;
    }

    public int getAccountId(){
        return this.accountId;
    }

    public String getOwnerName(){
        return this.ownerName;
    }

    public double getBalance(){
        return this.balance;
    }

    public boolean isActive(){
        return this.isActive;
    }

    public void setAccountName(String accountName){
        if(accountName != null && accountName.isEmpty() == false){
            this.ownerName = accountName;
        }
    }
}
