package repository;

import model.Cliente;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepositoryImpl implements ClienteRepository {

    private final List<Cliente> lista = new ArrayList<>();

    @Override
    public void salvar(Cliente cliente) {
        lista.add(cliente);
    }

    @Override
    public List<Cliente> listar() {
        return lista;
    }
}