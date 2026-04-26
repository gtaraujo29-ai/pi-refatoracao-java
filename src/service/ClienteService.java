package service;

import model.Cliente;
import repository.ClienteRepository;
import java.util.List;

public class ClienteService {

    private final ClienteRepository repository;

    // Injeção de dependência (DIP)
    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    // Regra de negócio
    public void cadastrarCliente(Cliente cliente) {

        if (cliente.getNome() == null || cliente.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome inválido");
        }

        if (cliente.getEmail() == null || !cliente.getEmail().contains("@")) {
            throw new IllegalArgumentException("Email inválido");
        }

        repository.salvar(cliente);
    }

    public List<Cliente> listarClientes() {
        return repository.listar();
    }
}