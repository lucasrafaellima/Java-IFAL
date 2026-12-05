package lista13.atividade2;

public class pagamentoBoleto extends pagamento {
    private int diasVencimento;

    public pagamentoBoleto(int codigoTransacao, double valorCompra, String dataPagamento, int diasVencimento) throws valorInvalidoException {
        super(codigoTransacao, valorCompra, dataPagamento);
        this.diasVencimento = diasVencimento;
    }

    @Override
    public double calcularValorFinal() {
        if (diasVencimento <= 5) {
            return super.getValorCompra() - (super.getValorCompra() * 0.02);
        } else if (diasVencimento <= 10) {
            return super.getValorCompra();
        } else {
            return super.getValorCompra() + (super.getValorCompra() * 0.02);
        }
    }

    public int getDiasVencimento() {
        return diasVencimento;
    }

}
