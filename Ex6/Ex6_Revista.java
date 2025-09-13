package org.example;

public class Ex6_Revista extends Ex6_Publicacao {
    private int edicao;

    public Ex6_Revista(String titulo, int ano, int edicao) {
        super(titulo, ano);
        this.edicao = edicao;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Edição: " + edicao);
    }
}
