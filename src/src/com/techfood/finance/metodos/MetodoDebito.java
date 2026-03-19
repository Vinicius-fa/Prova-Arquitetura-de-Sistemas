package finance.metodos;

import finance.MetodoPagamento;

public class MetodoDebito implements MetodoPagamento {

    @Override
    public double calcularTotal(double valorBase) {
        return valorBase; // Sem Acrécimo ou desconto
    }

    @Override
    public String getDescricao() {
        return "Cartão de débito (Sem acrécimo/desconto)";
    }
}
