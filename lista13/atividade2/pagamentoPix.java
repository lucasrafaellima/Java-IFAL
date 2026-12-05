package lista13.atividade2;

public class pagamentoPix extends pagamento {

    public pagamentoPix(int codigoTransacao, double valorCompra, String dataPagamento) throws valorInvalidoException {
        super(codigoTransacao, valorCompra, dataPagamento);
    }

    @Override
    public double calcularValorFinal() {
        if (super.getValorCompra() <= 500) {
            return super.getValorCompra() - (super.getValorCompra() * 0.03);
        } else {
            return super.getValorCompra() - (super.getValorCompra() * 0.05);
        }
    }

}
