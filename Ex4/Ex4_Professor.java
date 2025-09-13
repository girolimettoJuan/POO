package org.example;

public class Ex4_Professor extends Ex4_Pessoa {
    private double salario;

    public Ex4_Professor(String nome, int idade, double salario) {
        super(nome, idade);
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }
}
