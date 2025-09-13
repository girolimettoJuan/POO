package org.example;

public class Ex7_Vendedor extends Ex7_Funcionario {
    private double comissao;

    public Ex7_Vendedor(String nome, String matricula, double salarioBase, double comissao) {
        super(nome, matricula, salarioBase);
        this.comissao = comissao;
    }

    public double calcularSalarioFinal() {
        return getSalarioBase() + comissao;
    }
}
