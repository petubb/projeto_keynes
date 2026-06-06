package model;

public class Aluno {
	private int id;
	private String nome;
	private String matricula;
	private boolean ativo;


	private Turma turma;
	public Turma getTurma() {
		return turma;
	}
	public void setTurma(Turma turma) { 
		this.turma = turma;
	}
	
	

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getMatricula() {
		return matricula;
	}
	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public boolean isAtivo() {
		return ativo;
	}
	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}

}