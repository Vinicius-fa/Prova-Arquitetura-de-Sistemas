package finance.metodos;

import finance.MetodoPagamento;

public class metodoEspecie implements MetodoPagamento {

    private static final double DESCONTO = 0.92; // 8% de desconto

    @Override
    public double calcularTotal(double valorBase) {
        return valorBase * DESCONTO;
    }

    @Override
    public String getDescricao() {
        return "Espécie (8% de desconto)";
    }
}
