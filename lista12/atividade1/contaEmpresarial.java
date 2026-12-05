package lista12.atividade1;

public class contaEmpresarial extends conta implements tributavel, possuiLimite, cobraTarifa {
    public contaEmpresarial(int num, int agencia, String nomeCliente, double saldo) {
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
        } else if (valor + calcularTarifa() > saldoDisponivel()) {
            throw new saldoInsuficienteException("Valor invalido para realizar a operação.");
        }
    }

    @Override
    public double calcularImposto() {
        return super.getSaldo() * (5/100);
    }

    @Override
    public double saldoDisponivel() {
        return super.getSaldo() + (super.getSaldo() * (50/100));
    }

    @Override
    public double calcularTarifa() {
        return super.getSaldo() * (0.5/100);
    }

}
