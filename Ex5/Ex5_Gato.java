package org.example;

public class Ex5_Gato extends Ex5_Animal {
    public Ex5_Gato(String nome, int idade) {
        super(nome, idade);
    }

    public void miar() {
        System.out.println(nome + " está miando.");
    }
}
