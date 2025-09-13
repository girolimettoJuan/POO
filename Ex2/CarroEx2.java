package org.example;

public class CarroEx2 {
    private String marca;
    private String modelo;
    private int ano;
    private int velocidadeAtual;

    public CarroEx2() {
    }

    public CarroEx2(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidadeAtual = 0;
    }

    public void acelerar(int valor) {
        if (valor > 0) {
            this.velocidadeAtual += valor;
        }
    }

    public void frear(int valor) {
        if (valor > 0) {
            this.velocidadeAtual -= valor;
            if (this.velocidadeAtual < 0) {
                this.velocidadeAtual = 0;
            }
        }
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }
}
