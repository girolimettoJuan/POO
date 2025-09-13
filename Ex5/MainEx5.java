package org.example;

public class MainEx5 {
    public static void main(String[] args) {
        Ex5_Cachorro cachorro = new Ex5_Cachorro("Rex", 4);
        Ex5_Gato gato = new Ex5_Gato("Mimi", 2);

        cachorro.latir();
        gato.miar();
    }
}
