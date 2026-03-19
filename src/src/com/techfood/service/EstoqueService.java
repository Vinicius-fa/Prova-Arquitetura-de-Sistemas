package service;

import model.Prato;
import java.util.List;

public class EstoqueService {

    private final List<Prato> cardapio;

    public EstoqueService(List<Prato> cardapio) {
        this.cardapio = cardapio;
    }

    public boolean temEstoque(Prato prato, int estoque) {
        return prato.getEstoque() >= estoque;
    }

    public void darEntrada(int index, int estoque) {
        if(index < 0 || index >= cardapio.size()) {
            System.err.println("ERRO: Prato não encontrado");
            return;
        }
        cardapio.get(index).adicionarEstoque(estoque);
        System.out.printf("Estoque atualizado: %s -> %d unidades%n",
                cardapio.get(index).getNome(), cardapio.get(index).getEstoque());
    }

    public void darSaida(Prato prato, int quantidade) {
        prato.removerEstoque(quantidade);
    }

    public void listarEstoque() {
        System.out.println("\n--- ESTOQUE ATUAL ---");
        for (int i = 0; i < cardapio.size(); i ++) {
            System.out.printf("[%d] %s%n", i, cardapio.get(i));
        }
    }
}