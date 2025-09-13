package org.example;

public class MainEx3 {
    public static void main(String[] args) {
        Ex3_ContaBancaria conta = new Ex3_ContaBancaria("001", "Maria");
        conta.depositar(1000.0);
        conta.sacar(250.0);

        System.out.println("Número: " + conta.getNumero());
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Saldo: R$" + conta.getSaldo());
    }
}
