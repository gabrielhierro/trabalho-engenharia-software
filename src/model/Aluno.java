package model;

import java.time.LocalDate;

public class Aluno {
    private int idAluno;
    private String nome;
    private String email;
    private String telefone;
    private String endereco;
    private LocalDate dtNascimento;

    public Aluno(int idAluno, String nome, String email, String telefone, String endereco, LocalDate dtNascimento) {
        this.idAluno = idAluno;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
        this.dtNascimento = dtNascimento;
    }

    public int getIdAluno() { return idAluno; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public String getEndereco() { return endereco; }
    public LocalDate getDtNascimento() { return dtNascimento; }
}