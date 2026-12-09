package lista14.atividade2;

import java.util.ArrayList;

public abstract class conta {
    private cliente clientes;
    private int numeroConta;
    private double taxa;
    private double saldo;

    public conta(cliente clientes, int numeroConta, double taxa, double saldo) {
        this.clientes = clientes;
        this.numeroConta = numeroConta;
        this.taxa = taxa;
        this.saldo = saldo;
    }

    public void creditar(double valor) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("Valor invalido para creditar");
        } else {
            this.saldo += valor;
        }
    }

    public void debitar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("Valor invalido para debitar");
        } else if (valor > this.saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente para debitar");
        } else {
            this.saldo -= valor;
        }
    }

    abstract void atualizar();

    public double getSaldo() {
        return this.saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getTaxa() {
        return this.taxa;
    }

    public cliente getClientes() {
        return this.clientes;
    }

}
