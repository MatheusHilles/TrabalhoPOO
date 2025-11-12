package model;

import java.time.LocalDate;

public class MovimentoEstoque {

    private Produto produto;
    private LocalDate dataMovimento;
    private int quantidade;
    private String tipoMovimento;
    private double valorTotal;
 
    public MovimentoEstoque(Produto produto, LocalDate dataMovimento, int quantidade, String tipoMovimento, double valorTotal) {
        this.produto = produto;
        this.dataMovimento = dataMovimento;
        this.quantidade = quantidade;
        this.tipoMovimento = tipoMovimento;
        this.valorTotal = valorTotal;
    }

    
    public void calcularValorTotal() {
        if (produto != null) {
            this.valorTotal = produto.getPrecoUnitario() * quantidade;
            System.out.println("O valor total do movimento é: R$ " + String.format("%.2f", valorTotal));
        } else {
            System.out.println("Nenhum produto definido para calcular o valor total.");
        }
    }

    public void exibirImpactoNoSaldo() {
        if (produto != null) {
            String impacto = tipoMovimento.equalsIgnoreCase("ENTRADA") ? "aumentou" : "reduziu";
            System.out.println("O movimento de " + tipoMovimento + " em " + dataMovimento + " "
                    + impacto + " o estoque do produto " + produto.getNome() + " em "
                    + quantidade + " unidades.");
            System.out.println("Saldo atual do produto: " + produto.getQuantidadeEstoque() + " unidades.");
        } else {
            System.out.println("Nenhum produto definido para exibir o impacto no saldo.");
        }
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getTipoMovimento() {
        return tipoMovimento;
    }

    public void setTipoMovimento(String tipoMovimento) {
        this.tipoMovimento = tipoMovimento;
    }

    public LocalDate getDataMovimento() {
        return dataMovimento;
    }

    public double getValorTotal() {
        return valorTotal;
    }
}
