package entities;

import java.util.Map;
import java.util.TreeMap;

public class Banco {
    private String nome;
    private Map<String, Cliente> clienteMap;

    public Banco(String nome) {
        this.nome = nome;
        clienteMap = new TreeMap<>();
    }

    public String getNome() {
        return nome;
    }

    public Map<String, Cliente> getClienteMap() {
        return clienteMap;
    }
}
