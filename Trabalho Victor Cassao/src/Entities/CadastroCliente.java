package Entities;

import java.util.ArrayList;
import java.util.List;

public class CadastroCliente {
    private String nome;
    private String cpf;
    private String dataNascimento;
    private String celular;
    private List<Aluguel> historico;

    public CadastroCliente(String nome, String cpf, String dataNascimento, String celular){
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.celular = celular;
        this.historico = new ArrayList<>();
    }

    public void setNome (String nome){ this.nome = nome; }
    public String getNome(){ return nome; }

    public void setCpf (String cpf){ this.cpf = cpf; }
    public String getCpf(){ return cpf; }

    public void setDataNascimento(String dataNascimento){ this.dataNascimento = dataNascimento; }
    public String getDataNascimento(){ return dataNascimento; }

    public void setCelular(String celular){ this.celular = celular; }
    public String getCelular(){ return celular; }

    public void adicionarHistorico(Aluguel aluguel) { this.historico.add(aluguel); }
    public List<Aluguel> getHistorico() { return historico; }

    @Override
    public String toString() {
        return nome + " | CPF: " + cpf + " | Nasc: " + dataNascimento + " | Cel: " + celular;
    }
}