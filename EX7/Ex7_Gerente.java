package org.example;

public class Ex7_Gerente extends Ex7_Funcionario {
    private double bonusMensal;

    public Ex7_Gerente(String nome, String matricula, double salarioBase, double bonusMensal) {
        super(nome, matricula, salarioBase);
        this.bonusMensal = bonusMensal;
    }

    public double calcularSalarioFinal() {
        return getSalarioBase() + bonusMensal;
    }
}
