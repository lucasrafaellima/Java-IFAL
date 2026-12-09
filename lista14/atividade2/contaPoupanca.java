package lista14.atividade2;

import java.util.ArrayList;

public class contaPoupanca extends conta {
    public contaPoupanca(cliente clientes, int numeroConta, double taxa, double saldo) {
        super(clientes, numeroConta, taxa, saldo);
    }

    @Override
    public void atualizar() {
        super.setSaldo(super.getSaldo() + super.getTaxa());
        System.out.println("Saldo atualizado: " + super.getSaldo());
    }



}
