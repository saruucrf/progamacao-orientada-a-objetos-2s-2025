package atividade02;

public class Revista extends Material {
    private int edicao;

    public Revista(String tituloR, int anoR, int edicao) {
        super(tituloR, anoR);
        this.edicao = edicao;
    }

    
    @Override
    public void descricao() {
        System.out.println("Título: " + getTitulo());
        System.out.println("Ano de Publicação: " + getAnoPublicacao());
        System.out.println("Edição: " + edicao);
    }
}
