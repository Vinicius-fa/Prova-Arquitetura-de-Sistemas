package model;

public class Prato {
    private String nome;
    private double preco;
    private int estoque;

    public Prato(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }
    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public void adicionarEstoque(int qtd) { this.estoque += qtd; }
    public void removerEstoque(int qtd) { this.estoque -= qtd;}

    @Override
    public String toString() {
        return String.format("%-20s | R$ %2.f | Estoque: %d", nome, preco, estoque);
    }
}
