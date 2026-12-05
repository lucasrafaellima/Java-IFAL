package lista12.atividade1;

public class contaPoupanca extends conta implements remuneravel {
    public contaPoupanca(int num, int agencia, String nomeCliente, double saldo) {
        super(num, agencia, nomeCliente, saldo);
    }

    @Override 
    public void atualizar() {
        super.setSaldo(super.getSaldo() + renderJuros());
        double valor = super.getSaldo();
        System.out.println("Valor atualizado: " + valor);
    }

    @Override
    public double renderJuros() {
        return super.getSaldo() * (0.5/100);
    }

}
