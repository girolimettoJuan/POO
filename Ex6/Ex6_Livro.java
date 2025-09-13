package org.example;

public class Ex6_Livro extends Ex6_Publicacao {
    private String autor;

    public Ex6_Livro(String titulo, int ano, String autor) {
        super(titulo, ano);
        this.autor = autor;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Autor: " + autor);
    }
}
