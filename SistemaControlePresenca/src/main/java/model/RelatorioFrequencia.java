package model;

public class RelatorioFrequencia {
	private String nome;
    private int totalAulas;
    private int totalPresencas;
    private double percentual;
    private String matricula;
    
    public String getMatricula() {
		return matricula;
	}
	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public int getTotalAulas() {
		return totalAulas;
	}
	public void setTotalAulas(int totalAulas) {
		this.totalAulas = totalAulas;
	}
	
	public int getTotalPresencas() {
		return totalPresencas;
	}
	public void setTotalPresencas(int totalPresencas) {
		this.totalPresencas = totalPresencas;
	}
	
	public double getPercentual() {
		return percentual;
	}
	public void setPercentual(double percentual) {
		this.percentual = percentual;
	}
	
}
