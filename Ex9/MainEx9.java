package org.example;

public class MainEx9 {
    public static void main(String[] args) {
        Ex9_Aluno aluno = new Ex9_Aluno("João", "123.456.789-00", "2023001", 7.5);
        Ex9_Professor professor = new Ex9_Professor("Marcos", "987.654.321-00", "Matemática", 160);

        System.out.println("Aluno aprovado? " + aluno.verificarAprovacao());
        System.out.println("Salário do professor: R$" + professor.calcularSalarioMensal(50.0));
    }
}
