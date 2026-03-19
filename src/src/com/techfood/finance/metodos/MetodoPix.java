package finance.metodos;

import finance.MetodoPagamento;

public class MetodoPix implements MetodoPagamento {

    private static final double DESCONTO = 0.90; // 10% de desconto

    @Override
    public double calcularTotal(double valorBase) {
        return valorBase * DESCONTO;
    }

    @Override
    public String getDescricao() {
        return "PIX (10% de desconto)";
    }
}
