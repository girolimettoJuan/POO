package org.example;

import java.util.Date;

public class MainEx10 {
    public static void main(String[] args) {
        Ex10_Produto p1 = new Ex10_Produto(1, "Caneta", 2.5);
        Ex10_Produto p2 = new Ex10_Produto(2, "Caderno", 10.0);
        Ex10_Produto p3 = new Ex10_Produto(3, "Mochila", 150.0);

        Ex10_Pedido pedido = new Ex10_Pedido(1001, new Date());

        pedido.adicionarProduto(p1, 10); // 25.0
        pedido.adicionarProduto(p2, 3);  // 30.0
        pedido.adicionarProduto(p3, 1);  // 150.0

        System.out.println("Valor total do pedido: R$" + pedido.getValorTotal());
    }
}
