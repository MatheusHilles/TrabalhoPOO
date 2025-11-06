package com.mycompany.trabalho;

import java.time.LocalDate;
import java.util.List;

public class MovimentoEstoque {
    
    private Produto produto;
    private LocalDate dataMovimento;
    private int quantidade;
    private String tipoMovimento;
    private double valorTotal;
    
    public void registrarMovimento(Produto produto, int codigoProduto, String tipoMovimento, int quantidade, List<Produto> produtos) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigoProduto) {
                if (tipoMovimento.equalsIgnoreCase("ENTRADA")) {
                    p.setQuantidadeEstoque(p.getQuantidadeEstoque() + quantidade);
                } else if (tipoMovimento.equalsIgnoreCase("SAIDA")) {
                    if (p.getQuantidadeEstoque() >= quantidade) {
                        p.setQuantidadeEstoque(p.getQuantidadeEstoque() - quantidade);
                    } else {
                        System.out.println("Erro: estoque insuficiente para o produto " + p.getNome());
                        return;
                    }
                } else {
                    System.out.println("Tipo de movimento inválido. Use ENTRADA ou SAIDA.");
                    return;
                }
                System.out.println("Movimento registrado para o produto " + p.getNome());
                return;
            }
        }
        System.out.println("Produto com código " + codigoProduto + " não encontrado.");
    }
    
    public void calcularValorTotal() {
        if (produto != null) {
            this.valorTotal = produto.getPrecoUnitario() * quantidade;
            System.out.println("O valor total do movimento é: " + valorTotal);
        } else {
            System.out.println("Nenhum produto definido para poder calcular o valor");
        }
    }

    public void exibirImpactoNoSaldo() {
        if (produto != null) {
            String impacto = tipoMovimento.equalsIgnoreCase("ENTRADA") ? "aumentou" : "reduziu";
            System.out.println("O movimento de " + tipoMovimento + " " + impacto + " o estoque do produto "
                            + produto.getNome() + " em " + quantidade + " unidades.");
            System.out.println("Saldo atual do produto: " + produto.getQuantidadeEstoque() + " unidades.");
        } else {
            System.out.println("Nenhum produto definido para exibir o impacto no saldo.");
        }
    }

}
