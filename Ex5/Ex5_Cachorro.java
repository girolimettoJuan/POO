package org.example;

public class Ex5_Cachorro extends Ex5_Animal {
    public Ex5_Cachorro(String nome, int idade) {
        super(nome, idade);
    }

    public void latir() {
        System.out.println(nome + " está latindo.");
    }
}
