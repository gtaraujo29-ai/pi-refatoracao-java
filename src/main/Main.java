package main;

import model.Cliente;
import repository.ClienteRepository;
import repository.ClienteRepositoryImpl;
import service.ClienteService;

public class Main {

    public static void main(String[] args) {

        System.out.println("INICIOU"); // 🔥 linha de teste

        ClienteRepository repo = new ClienteRepositoryImpl();
        ClienteService service = new ClienteService(repo);

        try {

            // Cadastrar clientes
            service.cadastrarCliente(new Cliente(1, "João", "joao@email.com"));
            service.cadastrarCliente(new Cliente(2, "Maria", "maria@email.com"));

            // Listar clientes
            System.out.println("=== LISTA DE CLIENTES ===");
            for (Cliente c : service.listarClientes()) {
                System.out.println(c);
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}