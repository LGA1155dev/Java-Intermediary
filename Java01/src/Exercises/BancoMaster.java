package Exercises;

import java.util.Scanner;

public class BancoMaster {
    private String titular;
    private int saldo;
    private int codigoBancario;
    public Scanner keyboard = new Scanner(System.in);

    public BancoMaster() {}

    public BancoMaster(String titular, int saldo, int codigoBancario) {
        this.titular = titular;
        this.saldo = saldo;
        this.codigoBancario = codigoBancario;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public int getCodigoBancario() {
        return codigoBancario;
    }

    public void setCodigoBancario(int codigoBancario) {
        this.codigoBancario = codigoBancario;
    }

    public void deposito(double valor) {
        System.out.print("Quanto deseja depositar na conta em R$ ");
        valor = keyboard.nextInt();

        System.out.print("Qual o codigo bancario: ");
        int mfa = keyboard.nextInt();

        if (mfa != this.codigoBancario) {
            for (int i = 1; i <= 3; i++) {
                System.out.print("numero de tentativas:" + i + " tente denovo: ");
                mfa = keyboard.nextInt();
            }
            System.out.println("Bloqueamos sua conta por questões de segurança!");
            return;
        } else {

            if (valor <= 0) {
                System.out.println("Operação inválida! O valor depositado não pode ser menor ou igual a zero.");
                return;
            } else {
                this.saldo += valor;
                System.out.println("Como você depositou " + valor + " R$ em sua conta, agora tem: " + this.saldo + " R$ em sua conta");
            }
        }
    }

    public void saque (double valor) {
        System.out.print("Quanto deseja sacar em R$ ");
        valor = keyboard.nextInt();

        System.out.print("Qual o código banacario: ");
        int mfa = keyboard.nextInt();

        if (mfa != this.codigoBancario) {
            for (int i = 1; i <= 3; i++) {
                System.out.print("Errou numero de tentatativas:  " + i + " , tente novamente: ");
                mfa = keyboard.nextInt();
            }
            System.out.println("Bloqueamos sua conta por questões de segurança!");
            return;
        } else {

            if (valor <= 0) {
                System.out.println("Não é possivel sacar um valor negativo ou igual a zero.");
            } else {
                this.saldo -= valor;
                System.out.println("Como você sacou " + valor + " R$ agora tem " + this.saldo + " R$ em sua conta.");
            }
        }
    }
}
