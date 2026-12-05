package lista11.atividade1;

public class contaCorrente extends conta implements tributavel, possuiLimite, cobraTarifa {
     
    public contaCorrente(int num, int agencia, String nomeCLiente, double saldo) {
        super(num, agencia, nomeCLiente, saldo);
    }

    @Override 
    public double calcularImposto() {
        return super.getSaldo() * 0.01;
    }
    
    @Override
    public double calcularTarifa() {
        return super.getSaldo() * 0.01;
    }

    @Override 
    public double saldoDisponivel() {
        return super.getSaldo() * 0.2;
    }

    @Override 
    public void atualizar() {
        double tarifa = calcularTarifa();

        super.setSaldo(super.getSaldo() - tarifa);
        System.out.println("Saldo atualizado: " + super.getSaldo());

    }

}
