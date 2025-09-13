package org.example;
public class MainEx2 {
    public static void main(String[] args) {
        CarroEx2 carro1 = new CarroEx2("Toyota", "Corolla", 2020);
        CarroEx2 carro2 = new CarroEx2("Honda", "Civic", 2021);

        carro1.acelerar(50);
        carro1.frear(20);

        carro2.acelerar(30);
        carro2.frear(10);

        System.out.println("Carro 1: " + carro1.getMarca() + " " + carro1.getModelo() + ", Velocidade Atual: " + carro1.getVelocidadeAtual());
        System.out.println("Carro 2: " + carro2.getMarca() + " " + carro2.getModelo() + ", Velocidade Atual: " + carro2.getVelocidadeAtual());
    }
}
