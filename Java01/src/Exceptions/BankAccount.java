package Exceptions;

public class BankAccount {
    private String owner;
    private WithDrawException withDrawException;
    private double balance;

    public BankAccount(String owner,WithDrawException withDrawException) {
        this.withDrawException = withDrawException;
        this.owner = owner;
    }

    public double deposit(double mount) {
        if (mount <= 0)
            withDrawException.getMessage();
        else
            this.balance += mount;

        return this.balance;
    }

    public double withdraw(double mount) {
        if (mount <= 0)
            System.out.println(withDrawException.getMessage());
        else
            this.balance -= mount;

        return this.balance;
    }

    public double getBalance() {
        return this.balance;
    }

    public void imprimir () {
        System.out.println("=-=-==-=-==-= Imprimindo =-=--=-=-==-=-=");
        System.out.println("Titular: " + owner);
        System.out.println(balance + " R$");
    }
}
