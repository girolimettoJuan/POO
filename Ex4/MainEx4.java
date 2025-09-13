package org.example;

public class MainEx4 {
    public static void main(String[] args) {
        Ex4_Aluno aluno = new Ex4_Aluno("Lucas", 19, "2023101");
        Ex4_Professor professor = new Ex4_Professor("Ana", 40, 5500.0);

        System.out.println("Aluno: " + aluno.getNome() + ", Idade: " + aluno.getIdade() + ", Matrícula: " + aluno.getMatricula());
        System.out.println("Professor: " + professor.getNome() + ", Idade: " + professor.getIdade() + ", Salário: R$" + professor.getSalario());
    }
}
