package atividade02;

public class Colecao implements ItemEmprestavel {
    private String proprietario;
    private Integer qtdItens;


public Colecao(String proprietario, Integer qtdItens) {
    this.proprietario = proprietario;
    this.qtdItens = qtdItens;
}

    public String getProprietario() {
        return this.proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public Integer getQtdItens() {
        return this.qtdItens;
    }

    public void setQtdItens(Integer qtdItens) {
        this.qtdItens = qtdItens;
    }

    public void exibirInfo(){
        System.out.println("Proprietário " + this.proprietario);
        System.out.println("Qtd. de itens emprestados: " + this.qtdItens);
    }
}
