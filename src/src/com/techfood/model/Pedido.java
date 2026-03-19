package model;

public class Pedido {
    private Prato prato;
    private int quantidade;
    private boolean delivery;

    public Pedido(Prato prato, int quantidade, boolean delivery) {
        this.prato = prato;
        this.quantidade = quantidade;
        this.delivery = delivery;
    }

    public Prato getPrato() {
        return prato;
    }
    public void setPrato(Prato prato) {
        this.prato = prato;
    }

    public int getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public boolean isDelivery() {
        return delivery;
    }
    public void setDelivery(boolean delivery) {
        this.delivery = delivery;
    }

    public double getValorBase() {
        return prato.getPreco() * quantidade;
    }
}