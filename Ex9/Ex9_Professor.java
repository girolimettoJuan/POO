package org.example;

public class Ex9_Professor extends Ex9_Pessoa {
    private String disciplina;
    private int cargaHoraria;

    public Ex9_Professor(String nome, String cpf, String disciplina, int cargaHoraria) {
        super(nome, cpf);
        this.disciplina = disciplina;
        this.cargaHoraria = cargaHoraria;
    }

    public double calcularSalarioMensal(double valorHora) {
        return cargaHoraria * valorHora;
    }
}
