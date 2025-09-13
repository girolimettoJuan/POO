package org.example;

public class MainEx7 {
    public static void main(String[] args) {
        Ex7_Gerente gerente = new Ex7_Gerente("Carlos", "G01", 5000.0, 1500.0);
        Ex7_Vendedor vendedor = new Ex7_Vendedor("Ana", "V01", 3000.0, 800.0);

        System.out.println("Salário final do Gerente: R$" + gerente.calcularSalarioFinal());
        System.out.println("Salário final do Vendedor: R$" + vendedor.calcularSalarioFinal());
    }
}
