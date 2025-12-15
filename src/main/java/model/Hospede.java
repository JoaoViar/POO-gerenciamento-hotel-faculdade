package model;

import java.time.LocalDate;

public class Hospede {
    private int id;
    private String nome;
    private String cpf;
    private String rg;
    private String telefone;
    private String endereco;
    private LocalDate dataNascimento;

    public Hospede(int id, String nome, String cpf, String rg, String telefone, String endereco, LocalDate dataNascimento) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.rg = rg;
        this.telefone = telefone;
        this.endereco = endereco;
        this.dataNascimento = dataNascimento;
    }

    public Hospede(String nome, String cpf, String rg, String telefone, String endereco, LocalDate dataNascimento) {
        this(0, nome, cpf, rg, telefone, endereco, dataNascimento);
    }

    public Hospede() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getRg() { return rg; }
    public void setRg(String rg) { this.rg = rg; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }
}