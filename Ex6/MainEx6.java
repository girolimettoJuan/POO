package org.example;

public class MainEx6 {
    public static void main(String[] args) {
        Ex6_Publicacao[] publicacoes = new Ex6_Publicacao[2];

        publicacoes[0] = new Ex6_Livro("Java Avançado", 2020, "José Silva");
        publicacoes[1] = new Ex6_Revista("Tech Magazine", 2022, 45);

        for (Ex6_Publicacao p : publicacoes) {
            p.exibirInformacoes();
            System.out.println();
        }
    }
}
