package org.example;

public class Ex6_Publicacao {
    protected String titulo;
    protected int ano;

    public Ex6_Publicacao(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo + ", Ano: " + ano);
    }
}
