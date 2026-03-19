package service;

import finance.MetodoPagamento;
import model.Pedido;

public class VendaService {

    private final EstoqueService estoqueService;
    private double faturamentoTotal = 0;

    public VendaService(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    public void processarVenda(Pedido pedido, MetodoPagamento pagamento, EstrategiaFrete frete) {
        if (!estoqueService.temEstoque(pedido.getPrato(), pedido.getQuantidade())) {
            System.out.println("ERRO: Estoque insuficiente!");
            return;
        }

        double valorBase = pedido.getValorBase();
        double valorFrete = frete.calcularFrete(valorBase);
        double valorFinal = pagamento.calcularTotal(valorBase + valorFrete);

        estoqueService.darSaida(pedido.getPrato(), pedido.getQuantidade());

        faturamentoTotal += valorFinal;

        System.out.println("\n===== NOTA FISCAL =====");
        System.out.printf("Prato    : %s (x%d)%n", pedido.getPrato().getNome(), pedido.getQuantidade());
        System.out.printf("SubTotal : R$ %.2f%n", valorBase);
        System.out.printf("Frete    : R$ %.2f% [%s]%n", valorFrete, frete.getDescricao());
        System.out.printf("Pagamento: %s%n", pagamento.getDescricao());
        System.out.printf("TOTAL : RS %.2f%n", valorFinal);
        System.out.println("=========================");
    }

    public double getFaturamentoTotal() { return faturamentoTotal; }
}
