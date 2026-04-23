package com.projetos.siscapacit;

public class ServidorPublico {

    private int matricula;
    private String nome;
    private String cargo;
    private String lotacao;
    private String email;
    private double salario;
	private String orgao;

    // Construtor vazio
    public ServidorPublico() {
    }

    // Construtor completo
    public ServidorPublico(int matricula, String nome, String cargo,String orgao, String lotacao, String email, double salario) {
        this.matricula = matricula;
        this.nome = nome;
        this.cargo = cargo;
        this.orgao = orgao;
        this.lotacao = lotacao;
        this.email = email;
        this.salario = salario;
    }

    // Getters e Setters
    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo( String cargo) {
        this.cargo = cargo;
        
    }
    public String getOrgao() {
        return getOrgao();
    }

    public void setOrgao(String orgao) {
        this.orgao = orgao;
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
        return "ServidorPublico{" +
                "matricula='" + matricula + '\'' +
                ", nome='" + nome + '\'' +
                ", cargo='" + cargo + '\'' +
                ", lotacao='" + lotacao + '\'' +
                ", email='" + email + '\'' +
                ", salario=" + salario +
                '}';
    }

	public void remove(ServidorPublico servidor) {
		// TODO Auto-generated method stub
		
	}
}