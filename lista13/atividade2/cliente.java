package lista13.atividade2;

import java.util.ArrayList;

public class cliente {
    private String cpf;
    private String nome;
    private ArrayList<pagamento> pagamentos;

    public cliente(String cpf, String nome) throws cpfInvalidoException {
        if (cpf.length() != 11) {
            throw new cpfInvalidoException("O CPF deve possuir 11 digitos.");
        }
        this.cpf = cpf;
        this.nome = nome;
        this.pagamentos = new ArrayList<>();
    }

    public void adicionarPagamento(pagamento p) {
        this.pagamentos.add(p);
    }

    public double calcularTotalCompras() {
        double total = 0;
        for (pagamento p : pagamentos) {
            total += p.calcularValorFinal();
        }
        return total;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<pagamento> getPagamentos() {
        return pagamentos;
    }

}
