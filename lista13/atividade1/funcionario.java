package lista13.atividade1;

abstract public class funcionario {
    private int matricula;
    private String nome;
    private double salarioBase;

    public funcionario(int matricula, String nome, double salarioBase) throws valorInvalidoException {
        if (salarioBase < 0) {
            throw new valorInvalidoException("O salario base nao pode ser menor que zero.");
        }
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public void aplicarAumento(double percentual) throws valorInvalidoException {
        double novoSalario = this.salarioBase + (this.salarioBase * (percentual / 100));
        if (novoSalario < 0) {
            throw new valorInvalidoException("O aumento resultaria em um salario menor que zero.");
        }
        this.salarioBase = novoSalario;
    }

    abstract public double calcularSalario();

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

}
