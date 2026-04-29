package entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cliente {
    private String nome;
    private String cpf;
    private String senha;
    private List<Conta> listaDeConta;

    public Cliente(){
    }

    public Cliente(String nome, String cpf, String password) {
        this.nome = nome;
        this.cpf = cpf;
        this.senha = password;
        listaDeConta = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha){
        this.senha = senha;
    }

    public List<Conta> getListaDeConta(){
        return listaDeConta;
    }

    public void adicionarConta(Conta conta){
        listaDeConta.add(conta);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(cpf, cliente.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cpf);
    }

    @Override
    public String toString() {
        return "Cliente = " + nome +
                ", CPF: " + cpf +
                ", Contas: " + listaDeConta;
    }
}


