package lista14.atividade1;

public class editora {
    private String codigo;
    private String nomeInstituicao;
    private String paisOrigem;
    private String anoFundacao;

    public editora(String codigo, String nomeInstituicao, String paisOrigem, String anoFundacao) {
        this.codigo = codigo;
        this.nomeInstituicao = nomeInstituicao;
        this.paisOrigem = paisOrigem;
        this.anoFundacao = anoFundacao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNomeInstituicao() {
        return this.nomeInstituicao;
    }

    public String getPaisOrigem() {
        return this.paisOrigem;
    }

    public String getAnoFundacao() {
        return this.anoFundacao;
    }

}
