package lista13.atividade1;

public class estagiario extends funcionario {

    public estagiario(int matricula, String nome, double salarioBase) throws valorInvalidoException {
        super(matricula, nome, salarioBase);
    }

    @Override
    public double calcularSalario() {
        return super.getSalarioBase() * 0.60;
    }

}
