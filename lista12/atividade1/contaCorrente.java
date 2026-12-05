package lista12.atividade1;

public class contaCorrente extends conta implements tributavel, possuiLimite, cobraTarifa {
    public contaCorrente(int num, int agencia, String nomeCliente, double saldo) {
        super(num, agencia, nomeCliente, saldo);
    }

    @Override
    public void atualizar() {
        super.setSaldo(super.getSaldo() - calcularImposto());
        double valor = super.getSaldo();
        System.out.println("Valor atualizado: " + valor);

    }

    @Override
    public void debitar(double valor) throws saldoInsuficienteException {
        if (valor + calcularTarifa() <= saldoDisponivel()) {
            super.setSaldo(super.getSaldo() - (valor + calcularTarifa()));
            System.out.println("Valor atual: " + super.getSaldo());
        } else {
            throw new saldoInsuficienteException("Saldo insuficiente para realizar a operação.");
        }
    }

    @Override
    public double calcularImposto() {
        return super.getSaldo() * (1 / 100);
    }

    @Override 
    public double saldoDisponivel() {
        return super.getSaldo() + (super.getSaldo() * (20 / 100));
    }

    @Override
    public double calcularTarifa() {
        return super.getSaldo() * (1 / 100);
    }

}
