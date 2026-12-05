package lista11.atividade1;

public class contaEmpresarial extends conta implements tributavel, possuiLimite, cobraTarifa {
    public contaEmpresarial(int num, int agencia, String nomeCliente, double saldo) {
        super(num, agencia, nomeCliente, saldo);
    }

    public double calcularImposto() {
        return super.getSaldo() * 0.05;
    }

    public double saldoDisponivel() {
        return super.getSaldo() * 0.5;
    }

    public double calcularTarifa() {
        return super.getSaldo() * 0.005;
    }

    public void atualizar() {
        double imposto = calcularImposto();
        super.setSaldo(super.getSaldo() - imposto);
        System.out.println("Saldo atualizado: " + super.getSaldo());
    }

}
