package org.example;

public class Ex9_Aluno extends Ex9_Pessoa {
    private String matricula;
    private double notaFinal;

    public Ex9_Aluno(String nome, String cpf, String matricula, double notaFinal) {
        super(nome, cpf);
        this.matricula = matricula;
        this.notaFinal = notaFinal;
    }

    public boolean verificarAprovacao() {
        return notaFinal >= 6.0;
    }
}
