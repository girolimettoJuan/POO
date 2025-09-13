package org.example;

public class MainEx8 {
    public static void main(String[] args) {
        Ex8_Carro carro = new Ex8_Carro("Toyota", "Corolla", 2020, 80000.0, 4);
        Ex8_Moto moto = new Ex8_Moto("Yamaha", "Fazer", 2021, 25000.0, 250);

        int anoAtual = 2025;

        System.out.println("Valor de revenda do carro: R$" + carro.calcularValorRevenda(anoAtual));
        System.out.println("Valor de revenda da moto: R$" + moto.calcularValorRevenda(anoAtual));
    }
}
