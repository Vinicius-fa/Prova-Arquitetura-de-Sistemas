package service;

public class FreteDelivery implements EstrategiaFrete{

    private static final double FRETE_FIXO = 15.00;
    private static final double VALOR_GRATIS = 100.00;

    @Override
    public double calcularFrete(double valorPedido) {
        if(valorPedido >= VALOR_GRATIS) {
            return 0.0; // Frete grátis acima de R$100
        }
        return FRETE_FIXO;
    }

    @Override
    public String getDescricao() {
        return "Delivery (R$15,00 Fixo ou grátis acima de RS100,00";
    }
}
