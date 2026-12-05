package lista11.atividade1;

public class contaInvestimento extends conta implements remuneravel, tributavel {
    public contaInvestimento(int num, int agencia, String nomeCliente, double saldo) {
        super(num, agencia, nomeCliente, saldo);
    }

    @Override 
    public double renderJuros() {
        return super.getSaldo() * 0.01;
    }

    @Override 
    public double calcularImposto() {
        return super.getSaldo() * 0.15;
    }

    @Override 
    public void atualizar() {
        double juros = renderJuros();
        double imposto = calcularImposto();
        super.setSaldo(super.getSaldo() + juros - imposto);
        System.out.println("Saldo atualizado: " + super.getSaldo());
    }

}