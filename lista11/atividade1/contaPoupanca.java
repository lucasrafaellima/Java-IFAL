package lista11.atividade1;

public class contaPoupanca extends conta implements remuneravel {
    
    public contaPoupanca(int num, int agencia, String nomeCLiente, double saldo) {
        super(num, agencia, nomeCLiente, saldo);
    }

    @Override 
    public double renderJuros() {
        return super.getSaldo() * 0.005;
    }

    public void atualizar() {
        double juros = renderJuros();
        super.setSaldo(super.getSaldo() + juros);
        System.out.println("Saldo atualizado: " + super.getSaldo());
    }

}
 