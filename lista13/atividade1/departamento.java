package lista13.atividade1;

import java.util.ArrayList;

public class departamento {
    private int codigo;
    private String nome;
    private String sigla;
    private ArrayList<funcionario> funcionarios;

    public departamento(int codigo, String nome, String sigla) {
        this.codigo = codigo;
        this.nome = nome;
        this.sigla = sigla;
        this.funcionarios = new ArrayList<>();
    }

    public void adicionarFuncionario(funcionario f) {
        this.funcionarios.add(f);
    }

    public double calcularFolha() {
        double total = 0;
        for (funcionario f : funcionarios) {
            total += f.calcularSalario();
        }
        return total;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getSigla() {
        return sigla;
    }

    public ArrayList<funcionario> getFuncionarios() {
        return funcionarios;
    }

}
