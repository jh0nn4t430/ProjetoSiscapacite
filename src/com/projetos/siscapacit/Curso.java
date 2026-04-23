package com.projetos.siscapacit;

public class Curso {

    private String nome;
    private String orgao;
    private String cargo;
    private String lotacao;
    private String email;
    private double salario;

    // Construtor vazio
    public Curso() {
    }

    // Construtor completo
    public Curso(String nome, String orgao, String cargo, String lotacao, String email, double salario) {
        this.nome = nome;
        this.orgao = orgao;
        this.cargo = cargo;
        this.lotacao = lotacao;
        this.email = email;
        this.salario = salario;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getOrgao() {
        return orgao;
    }

    public void setOrgao(String orgao) {
        this.orgao = orgao;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getLotacao() {
        return lotacao;
    }

    public void setLotacao(String lotacao) {
        this.lotacao = lotacao;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    // Método toString
    @Override
    public String toString() {
        return "Curso{" +
                "nome='" + nome + '\'' +
                ", orgao='" + orgao + '\'' +
                ", cargo='" + cargo + '\'' +
                ", lotacao='" + lotacao + '\'' +
                ", email='" + email + '\'' +
                ", salario=" + salario +
                '}';
    }
}

