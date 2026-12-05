package lista13.atividade1;

public class assistenteAdministrativo extends funcionario {

    public assistenteAdministrativo(int matricula, String nome, double salarioBase) throws valorInvalidoException {
        super(matricula, nome, salarioBase);
    }

    @Override
    public double calcularSalario() {
        return super.getSalarioBase() + (super.getSalarioBase() * 0.05);
    }

}
