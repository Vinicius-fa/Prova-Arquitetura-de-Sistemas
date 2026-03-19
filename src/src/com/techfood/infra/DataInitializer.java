package infra;

import model.Funcionario;
import model.Prato;

import java.util.ArrayList;
import java.util.List;

public class DataInitializer {

    public static List<Funcionario> criarFuncionarios() {
        List<Funcionario> lista = new ArrayList<>();
        lista.add(new Funcionario("Vinicius (Dono)", "Gerente", 8000));
        lista.add(new Funcionario("Victor", "Segurança", 6500));
        lista.add(new Funcionario("Victoria", "Caixa", 2000));
        lista.add(new Funcionario("Gustavo", "Caixa", 2000));
        lista.add(new Funcionario("Pablo", "Cozinheiro", 4500));
        lista.add(new Funcionario("Lorhan", "Garçom", 2500));
        lista.add(new Funcionario("Heloisa", "Garçom", 2500));
        lista.add(new Funcionario("Lucas", "Limpeza", 1200));
        lista.add(new Funcionario("Bruno", "Motoboy", 3000));
        return lista;
    }

    public static List<Prato> criarCardapio() {
        List<Prato> lista = new ArrayList<>();
        lista.add(new Prato("Feijoada Completa", 45.0, 10));
        lista.add(new Prato("Muqueca de Peixe", 65.0, 5));
        lista.add(new Prato("Baião de Dois", 35, 8));
        lista.add(new Prato("Acaraje", 25.0, 15));
        lista.add(new Prato("Pato no Tucupi", 80, 3));
        lista.add(new Prato("Vaca Atolada", 40.0, 7));
        lista.add(new Prato("Arroz Carreteiro", 30, 12));
        lista.add(new Prato("Pão de Queijo Porção", 15, 20));
        lista.add(new Prato("Barreado", 50.0, 6));
        lista.add(new Prato("Tacacá", 28.0, 10));
        return lista;
    }
}
