package lista13.atividade1;

public class gerente extends funcionario {

    public gerente(int matricula, String nome, double salarioBase) throws valorInvalidoException {
        super(matricula, nome, salarioBase);
    }

    @Override
    public double calcularSalario() {
        return super.getSalarioBase() + (super.getSalarioBase() * 0.20);
    }

}
