package Exercises.test;

import Exercises.BancoMaster;

public class BancoMasterTest01 {
    public static void main(String[] args) {
        BancoMaster bancoMaster = new BancoMaster();
        bancoMaster.setTitular("Gabriel");
        bancoMaster.saque(199);
        bancoMaster.deposito(188);
    }
}
