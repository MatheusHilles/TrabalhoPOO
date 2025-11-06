/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabalho;

import java.util.ArrayList;
import java.util.List;
 
public class Estoque {
    
    private List<Produto> produtos = new ArrayList<>();;
    private List<MovimentoEstoque> movimentos = new ArrayList<>();;

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }

    public List<MovimentoEstoque> getMovimentos() {
        return movimentos;
    }

    public void setMovimentos(List<MovimentoEstoque> movimentos) {
        this.movimentos = movimentos;
    }

   
    
    public void adicionarProduto (Produto produto) {
        produtos.add(produto);
        System.out.println("O produto foi adcionado");
    }
    
    public void removerProduto (Produto produto) {
        produtos.remove(produto);
        System.out.println("O produto foi removido");
    }
    
    public void atualizarProduto (Produto produtoAtualizado) {
    for (int i = 0; i < produtos.size(); i++) {
        Produto p = produtos.get(i);
        if (p.getCodigo() == produtoAtualizado.getCodigo()) {
            produtos.set(i, produtoAtualizado);
            System.out.println("O produto foi atualizado");
            return;
        }
    }
    System.out.println("Produto não encontrado");
}

    
    public void consultarSaldo() {
        int total = 0;
        for (Produto p : produtos) {
            total += p.getQuantidadeEstoque();
        }
        System.out.println("O estoque total é de " + total + " unidades");
    }
    
    public void consultarProdutoPorCodigo(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                System.out.println("Produto encontrado:");
                System.out.println("Código: " + p.getCodigo());
                System.out.println("Nome: " + p.getNome());
                System.out.println("Quantidade: " + p.getQuantidadeEstoque());
                return;
            }
        }
        System.out.println("Produto com código " + codigo + " não encontrado.");
}

    
}
    