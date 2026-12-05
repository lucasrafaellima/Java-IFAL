package lista13.atividade2;

public class pagamentoCartao extends pagamento {
    private int quantidadeParcelas;

    public pagamentoCartao(int codigoTransacao, double valorCompra, String dataPagamento, int quantidadeParcelas) throws valorInvalidoException {
        super(codigoTransacao, valorCompra, dataPagamento);
        this.quantidadeParcelas = quantidadeParcelas;
    }

    @Override
    public double calcularValorFinal() {
        if (quantidadeParcelas == 1) {
            return super.getValorCompra();
        } else if (quantidadeParcelas <= 6) {
            return super.getValorCompra() + (super.getValorCompra() * 0.05);
        } else {
            return super.getValorCompra() + (super.getValorCompra() * 0.10);
        }
    }

    public int getQuantidadeParcelas() {
        return quantidadeParcelas;
    }

}
