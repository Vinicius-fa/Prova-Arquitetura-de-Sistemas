import finance.MetodoPagamento;
import hr.FuncionarioService;
import hr.SalarioService;
import infra.DataInitializer;
import model.Funcionario;
import model.Pedido;
import model.Prato;
import service.*;

import java.util.List;
import java.util.Scanner;

public class App {

    private static FuncionarioService funcionarioService;
    private static SalarioService salarioService;
    private static CardapioService cardapioService;
    private static EstoqueService estoqueService;
    private static VendaService vendaService;

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        List<Funcionario> funcionarios = DataInitializer.criarFuncionarios();
        List<Prato> cardapio = DataInitializer.criarCardapio();

        funcionarioService = new FuncionarioService(funcionarios);
        salarioService = new SalarioService(funcionarios);
        cardapioService =  new CardapioService(cardapio);
        estoqueService = new EstoqueService(cardapio);
        vendaService = new VendaService(estoqueService);

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n"+"".repeat(32));
            System.out.println("          TECFOOD MENU");
            System.out.println("1 - Gerenciar Funcionários");
            System.out.println("2 - Pagamentos / Salários");
            System.out.println("3 - Gerenciar Cardápio");
            System.out.println("4 - Gerenciar Estoque");
            System.out.println("5 - Realizar Venda");
            System.out.println("6 - Relatório de faturamento");
            System.out.println("0 - sair");
            System.out.println("".repeat(32));
            System.out.println("Escolha : ");
            opcao = lerInt();

            switch (opcao) {
                case 1:
                    menuFuncionarios();
                case 2:
                    menuSalarios();
                case 3:
                    menuCardapio();
                case 4:
                    menuEstoque();
                case 5:

                case 6:

                case 0:
                    System.out.println("Encerrando sistema...");
                default:
                    System.out.println("Opção invalida");
            }
        }
        scanner.close();
    }

    private static void menuFuncionarios() {
        System.out.println("\n-- Funcionarios: 1-Listar / 2-contratar / 3-demitir / 4-editar --");
        int sub = scanner.nextInt();
        switch (sub) {
            case 1:
                funcionarioService.listar();
            case 2:
                System.out.println("Nome: "); String nome = lerTexto();
                System.out.println("Cargo: "); String cargo = lerTexto();
                System.out.println("Salario: "); double salario = lerDouble();
                funcionarioService.contratar(nome, cargo, salario);
            case 3:
                funcionarioService.listar();
                System.out.println("ID para demitir: ");
                funcionarioService.demitir(lerInt());
            case 4:
                funcionarioService.listar();
                System.out.println("ID para editar: "); int id =  lerInt();
                System.out.println("Novo nome: ");  nome = lerTexto();
                System.out.println("Novo cargo: "); cargo = lerTexto();
                funcionarioService.editar(id, nome, cargo);
            default:
                System.out.println("Opção invalida");
        }
    }

    private static void menuSalarios() {
        System.out.println("\n-- Salários: 1-Aplicar aumento / 2-Folha de Pagamento");
        int sub = lerInt();
        switch (sub) {
            case 1:
                funcionarioService.listar();
                System.out.println("ID do funcionario"); int id = lerInt();
                System.out.println("% do aumento: "); double pct = lerDouble();
                salarioService.aplicarAumento(id, pct);
            case 2:
                salarioService.exibirFolhaDePagamento();
            default:
                System.out.println("Opção invalida");
        }
    }

    private static void menuCardapio() {
        System.out.println("\n-- 1-Listar / 2-Cadastrar / 3-Excluir / 4-Editar --");
        int sub = lerInt();
        switch (sub) {
            case 1:
                cardapioService.listar();
            case 2:
                System.out.print("Nome do prato: "); String nome  = lerTexto();
                System.out.print("Preço        : "); double preco = lerDouble();
                System.out.print("Estoque ini. : "); int est      = lerInt();
                cardapioService.cadastrar(nome, preco, est);
            case 3:
                cardapioService.listar();
                System.out.print("ID para excluir: ");
                cardapioService.excluir(lerInt());
            case 4:
                cardapioService.listar();
                System.out.print("ID para editar : ");  int id      = lerInt();
                System.out.print("Novo nome      : ");  nome  = lerTexto();
                System.out.print("Novo preço     : ");  preco = lerDouble();
                cardapioService.editar(id, nome, preco);
            default:
                System.out.println("Opção inválida.");
        }
    }

    private static void menuEstoque() {
        estoqueService.listarEstoque();
        System.out.print("ID do prato para entrada: "); int id  = lerInt();
        System.out.print("Quantidade a adicionar  : "); int qtd = lerInt();
        estoqueService.darEntrada(id, qtd);
    }

    // HELPERS

    private static int lerInt() {
        try   { return Integer.parseInt(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }

    private static double lerDouble() {
        try   { return Double.parseDouble(scanner.nextLine().trim().replace(",", ".")); }
        catch (NumberFormatException e) { return 0.0; }
    }

    private static String lerTexto() {
        return scanner.nextLine().trim();
    }
}