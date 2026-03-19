package finance.metodos;

import finance.MetodoPagamento;

public class MetodoCredito implements MetodoPagamento {

    private static final double JUROS = 1.05 // 5% de juros

    @Override
    public double calcularTotal(double valorBase) {
        return valorBase * JUROS;
    }

    @Override
    public String getDescricao() {
        return "Cartão de crédito (+5% de juros)";
    }
}
