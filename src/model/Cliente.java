package model;

public class Cliente {

    private final int id;
    private String nome;
    private String email;

    // Construtor
    public Cliente(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Para imprimir bonito
    @Override
    public String toString() {
        return id + " - " + nome + " - " + email;
    }
}