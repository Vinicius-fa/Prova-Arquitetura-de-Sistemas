package finance.metodos;

import finance.MetodoPagamento;

public class MetodoBoleto implements MetodoPagamento {

    private static final double DESCONTO = 0.95; // 5% de desconto

    @Override
    public double calcularTotal(double valorBase) {
        return valorBase * DESCONTO;
    }

    @Override
    public String getDescricao() {
        return "Boleto (5% de desconto)";
    }
}
