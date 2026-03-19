package hr;

import model.Funcionario;

import java.util.List;

public class SalarioService implements IControleSalarial {

    private final List<Funcionario> funcionarios;

    public SalarioService(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    @Override
    public void aplicarAumento(int index, double porcentagem) {
        if (index < 0 || index >= funcionarios.size()) {
            System.out.println("ERRO: Funcionário não encontrado");
            return;
        }
        Funcionario f = funcionarios.get(index);
        double novoSalario = f.getSalario() * (1 + porcentagem / 100);
        f.setSalario(novoSalario);
        System.out.printf("Novo salário de %s: R$ %.2f%n", f.getNome(), novoSalario);
    }

    @Override
    public void exibirFolhaDePagamento() {
        double total = 0;
        System.out.println("\n--- FOLHA DE PAGAMENTO ---");
        for (Funcionario f : funcionarios) {
            System.out.printf("%-20 -> R$ %.2f%n", f.getNome(), f.getSalario());
            total += f.getSalario();
        }
        System.out.printf("%nTOTAL DA FOLHA: R$ %.2f%n", total);
    }
}