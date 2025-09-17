package Metodos_Construtor;

public class ConstrutorPessoa {

	public static void main(String[] args) {

		Pessoa jogador1 = new Pessoa("Neymar");
		Pessoa jogador2 = new Pessoa("CR7", 42);
		Pessoa jogador3 = new Pessoa("Firmino", 38, 1.80);
		Pessoa jogador4 = new Pessoa("Messi", 36, 1.75, 500);

		System.out.println("----JOGADOR 1----");

		System.out.println(jogador1.getNome());

		System.out.println("----JOGADOR 2----");

		System.out.println(jogador2.getNome());
		System.out.println(jogador2.getIdade());
		
		System.out.println("----JOGADOR 3----");

		System.out.println(jogador3.getNome());
		System.out.println(jogador3.getIdade());
		System.out.println(jogador3.getAltura());

		System.out.println("----JOGADOR 4----");

		System.out.println(jogador4.getNome());
		System.out.println(jogador4.getIdade());
		System.out.println(jogador4.getAltura());
		System.out.println(jogador4.getGols());
	}

}