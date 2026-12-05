package lista13.atividade2;

abstract public class pagamento {
    private int codigoTransacao;
    private double valorCompra;
    private String dataPagamento;

    public pagamento(int codigoTransacao, double valorCompra, String dataPagamento) throws valorInvalidoException {
        if (valorCompra <= 0) {
            throw new valorInvalidoException("O valor da compra deve ser maior que zero.");
        }
        this.codigoTransacao = codigoTransacao;
        this.valorCompra = valorCompra;
        this.dataPagamento = dataPagamento;
    }

    abstract public double calcularValorFinal();

    public int getCodigoTransacao() {
        return codigoTransacao;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public String getDataPagamento() {
        return dataPagamento;
    }

}
