import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    static Scanner scanner;

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("yosi", 1000.0);
        BankAccount acc2 = new BankAccount("bruno", 500.0);

        System.out.println("account ids");
        System.out.println("account 1 id: " + acc1.getAccountId());
        System.out.println("account 2 id: " + acc2.getAccountId());
        System.out.println();

        System.out.println("deposit 500 to account");
        System.out.println("status: " + acc1.deposit(500.0));
        System.out.println("account new balance: " + acc1.getBalance());
        System.out.println();

        System.out.println("withdraw 200 from account 2");
        System.out.println("status: " + acc2.withdraw(200.0));
        System.out.println("account new balance: " + acc2.getBalance());
        System.out.println();

        System.out.println("transfer 300 from account 1 to account 2");
        System.out.println("status: " + acc1.transferTo(acc2, 300.0));
        System.out.println("account 1 balance: " + acc1.getBalance());
        System.out.println("account 2 balance: " + acc2.getBalance());
        System.out.println();

        System.out.println("attempt to withdraw 10000 from account 1");
        System.out.println("status: " + acc1.withdraw(10000.0));
        System.out.println();

        System.out.println("print info for both accounts");
        System.out.println(acc1.getAccountInfo());
        System.out.println(acc2.getAccountInfo());
        System.out.println();

        System.out.println("total accounts created: " + BankAccount.getTotalAccounts());
        System.out.println();

        System.out.println("next account and third account create");
        System.out.println("next account id: " + BankAccount.getNextAccountId());
        BankAccount acc3 = new BankAccount("hanan", 250.0);
        System.out.println();

        System.out.println("trying to deposit negative and to deposit to same account");
        System.out.println("negative deposit status: " + acc1.deposit(-100.0));

        System.out.println("self transfer status: " + acc1.transferTo(acc1, 100.0));
        System.out.println();

        System.out.println("bank creation");
        Bank bank = new Bank("Bank Leumi", 1);
        bank.setAccounts(acc1, acc2);
        System.out.println("bank details:");
        System.out.println(bank.getBankInfo());
        System.out.println("total balance in bank: " + bank.getTotalBalance());
    }
}