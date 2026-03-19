package hr;

import model.Funcionario;

import java.util.List;

public class FuncionarioService {

    private final List<Funcionario> funcionarios;

    public FuncionarioService(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    public void listar() {
        System.out.println("\n--- FUNCIONARIOS ---");
        System.out.printf("%-4s %-20s %-15s %s%n", "ID", "Nome", "Cargo", "Salário");
        System.out.println("-".repeat(60));
        for (int i = 0; i < funcionarios.size(); i ++) {
            System.out.printf("[%2d] %s%n", i, funcionarios.get(i));
        }
    }

    public void contratar(String nome, String cargo, double salario) {
        funcionarios.add(new Funcionario(nome, cargo, salario));
        System.out.println("Funcionario '" + nome + "' Contratado!");
    }

    public void demitir(int index) {
        if (index < 0 || index >= funcionarios.size()) {
            System.out.println("ERRO: Funcionário não encontrado");
            return;
        }
        System.out.println("Funcionário '" + funcionarios.get(index).getNome() + "' Demitido");
        funcionarios.remove(index);
    }

    public void editar(int index, String novoNome, String novoCargo) {
        if (index < 0 || index >= funcionarios.size()) {
            System.out.println("ERRO: Funcionário não encontrado");
            return;
        }
        funcionarios.get(index).setNome(novoNome);
        funcionarios.get(index).setCargo(novoCargo);
        System.out.println("Dados atualizados com sucesso");
    }

    public Funcionario getFuncionario(int index) {
        if (index < 0 || index >= funcionarios.size()) return null;
        return funcionarios.get(index);
    }
}