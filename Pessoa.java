package Metodos_Construtor;

public class Pessoa {
	private String nome;
	private int idade;
	private double altura;
	private int gols;
	
	public Pessoa(String nome) {
		this.nome = nome;
	}
	
	public Pessoa(String nome, double altura) {
		this.nome = nome;
		this.altura = altura;
	}
	
	public Pessoa(String nome, int idade, double altura) {
		this.nome = nome;
		this.idade = idade;
		this.altura = altura;
	}
	
	public Pessoa(String nome, int idade, double altura, int gols) {
		this.nome = nome;
		this.idade = idade;
		this.altura = altura;
		this.gols = gols;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public int getIdade() {
		return idade;
	}
	
	public void setIdade(int idade) {
		this.idade = idade;
	}
	
	public double getAltura() {
		return altura;
	}
	
	public void setAltura(double altura) {
		this.altura = altura;
	}
	
	public int getGols() {
		return gols;
	}
	
	public void setGols(int gols) {
		this.gols = gols;
	}

}