package service;

public class FretePresencial implements EstrategiaFrete {

    @Override
    public double calcularFrete(double valorPedido) {
        return 0.0; // Sem Frete
    }

    @Override
    public String getDescricao() {
        return "presencial (Sem Frete)";
    }
}
