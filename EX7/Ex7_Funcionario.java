package org.example;

public class Ex7_Funcionario {
    private String nome;
    private String matricula;
    private double salarioBase;

    public Ex7_Funcionario(String nome, String matricula, double salarioBase) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }

    public double getSalarioBase() {
        return salarioBase;
    }
}
