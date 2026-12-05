package lista12.atividade1;

abstract public class conta {
    private int num;
    private int agencia;
    private String nomeCliente;
    private double saldo;

    public conta(int num, int agencia, String nomeCliente, double saldo) {
        this.num = num;
        this.agencia = agencia;
        this.nomeCliente = nomeCliente;
        this.saldo = saldo;
    }

    public void creditar(double valor) throws valorInvalidoException {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Credito realizado com sucesso. Novo saldo: " + this.saldo);
        } else {
            throw new valorInvalidoException("Valor inválido para crédito.");
        }
    }

    public void debitar(double valor) throws saldoInsuficienteException {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("Debito realizado com sucesso. Novo saldo: " + this.saldo);
        } else if (valor > this.saldo) {
            throw new saldoInsuficienteException("Saldo insuficiente para realizar o débito.");
        }
    }

    abstract void atualizar();

    public double getSaldo() {
        return this.saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNum() {
        return this.num;
    }

    public int getAgencia() {
        return this.agencia;
    }

    public String getNomeCliente() {
        return this.nomeCliente;
    }

}
