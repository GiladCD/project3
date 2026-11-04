public class Bank {
    String bankName;
    int bankCode;
    private BankAccount account1;
    private BankAccount account2;

    public Bank(String bankName, int bankCode) {
        this.bankName = bankName;
        this.bankCode = bankCode;
    }

    public void setAccounts(BankAccount a, BankAccount b) {
        this.account1 = a;
        this.account2 = b;
    }

    public double getTotalBalance() {
        double balance1 = (this.account1 != null) ? this.account1.getBalance() : 0;
        double balance2 = (this.account2 != null) ? this.account2.getBalance() : 0;
        return balance1 + balance2;
    }

    public String getBankInfo() {
        String info1 = (this.account1 != null) ? this.account1.getAccountInfo() : "No account";
        String info2 = (this.account2 != null) ? this.account2.getAccountInfo() : "No account";

        return "Bank Name: " + this.bankName + " Code: " + this.bankCode + "\n" +
                "Account 1: " + info1 + "\n" +
                "Account 2: " + info2;
    }

    public int getBankCode() {
        return bankCode;
    }

    public BankAccount getAccount1() {
        return account1;
    }

    public BankAccount getAccount2() {
        return account2;
    }
}
