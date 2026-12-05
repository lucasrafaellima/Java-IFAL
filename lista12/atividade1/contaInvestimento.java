package lista12.atividade1;

public class contaInvestimento extends conta implements remuneravel, tributavel {
    public contaInvestimento(int num, int agencia, String nomeCliente, double saldo) {
        super(num, agencia, nomeCliente, saldo);
    }

    @Override
    public void atualizar() {
        super.setSaldo(super.getSaldo() + renderJuros() - calcularImposto());
        double valor = super.getSaldo();
        System.out.println("Valor atualizado: " + valor);
    }

    @Override
    public double renderJuros() {
        return super.getSaldo() * (1/100);
    }

    @Override
    public double calcularImposto() {
        return super.getSaldo() * (15/100);
    }

}
