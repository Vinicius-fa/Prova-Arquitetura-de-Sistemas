package service;

import model.Prato;

import java.util.List;

public class CardapioService {

    private final List<Prato> cardapio;

    public CardapioService(List<Prato> cardapio) {
        this.cardapio = cardapio;
    }

    public void listar() {
        System.out.println("\n--- CARDÁPIO ---");
        for (int i = 0; i < cardapio.size(); i ++) {
            System.out.printf("[%d] %s%n", i, cardapio.get(i));
        }
    }

    public void cadastrar(String nome, double preco, int estoque) {
        cardapio.add(new Prato(nome, preco, estoque));
        System.out.println("Prato: '" + nome + "' Cadastrado com sucesso!");
    }

    public void excluir(int index) {
        if (index < 0 || index >= cardapio.size()) {
            System.out.println("ERRO: Prato não encontrado");
            return;
        }
        System.out.println("Prato: '" + cardapio.get(index).getNome() + "' Removido");
        cardapio.remove(index);
    }

    public void editar(int index, String novoNome, double novoPreco) {
        if (index < 0 || index >= cardapio.size()) {
            System.out.println("ERRO: Prato não encontrado");
            return;
        }

        cardapio.get(index).setNome(novoNome);
        cardapio.get(index).setPreco(novoPreco);
        System.out.println("Cardápio atualizado com sucesso!");
    }

    public Prato getPrato(int index) {
        if (index < 0 || index >= cardapio.size()) return null;
        return cardapio.get(index);
    }
}