package org.example;

public class Ex8_Moto extends Ex8_Veiculo {
    private int cilindradas;

    public Ex8_Moto(String marca, String modelo, int ano, double valorBase, int cilindradas) {
        super(marca, modelo, ano, valorBase);
        this.cilindradas = cilindradas;
    }

    public double calcularValorRevenda(int anoAtual) {
        int anosDeUso = anoAtual - getAno();
        return getValorBase() * (1 - 0.05 * anosDeUso);
    }
}
