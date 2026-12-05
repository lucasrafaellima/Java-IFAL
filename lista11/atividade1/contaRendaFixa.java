package lista11.atividade1;

public class contaRendaFixa extends conta implements remuneravel, tributavel, cobraTarifa{
    public contaRendaFixa(int num, int agencia, String nomeCliente, double saldo) {
        super(num, agencia, nomeCliente, saldo);
    }
    
    @Override 
    public double renderJuros() {
        return super.getSaldo() * 0.12;
    }

    @Override 
    public double calcularImposto() {
        return super.getSaldo() * 0.2;
    }

    @Override 
    public double calcularTarifa() {
        return super.getSaldo() * 0.008;
    }

    @Override 
    public void atualizar() {
        double juros = renderJuros();
        double tarifa = calcularTarifa();
        super.setSaldo(super.getSaldo() + juros - tarifa);
        System.out.println("Saldo atualizado: " + super.getSaldo());
    }

}
