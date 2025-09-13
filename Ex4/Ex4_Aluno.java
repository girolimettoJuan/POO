package org.example;

public class Ex4_Aluno extends Ex4_Pessoa {
    private String matricula;

    public Ex4_Aluno(String nome, int idade, String matricula) {
        super(nome, idade);
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }
}
