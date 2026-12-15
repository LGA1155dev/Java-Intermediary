package Exceptions.test;

import Exceptions.BankAccount;
import Exceptions.WithDrawException;

public class BankAccountTest01 {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount("Dexter", new WithDrawException("Erro, valor nulo ou negativo"));
        bankAccount.deposit(-999);
        bankAccount.getBalance();
        bankAccount.withdraw(0);
        bankAccount.deposit(1000);
        bankAccount.imprimir();
    }
}
