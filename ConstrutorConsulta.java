package Metodos_Construtor;

public class ConstrutorConsulta {

	public static void main(String[] args) {
		
		System.out.println("---- DIA, PACIENTE e DENTISTA----");
		
		Consulta data = new Consulta("Terça-feira");
		Consulta nomEpaciente = new Consulta("Luan");
		Consulta nomEdentista = new Consulta("Abraão");
		System.out.println("A consulta será em uma " + data + " com o paciente " + nomEpaciente + " atentendido por " + nomEdentista);
		
		System.out.println("---- DATA e NOME P ----");
		
		Consulta data2 = new Consulta("Terça-feira");
		Consulta nomepaciente = new Consulta("Luan");
		System.out.println("O nome do paciente é " + nomepaciente + " e será atendido na " + data2);
		
		System.out.println("---- DATA ----");
		
		Consulta data3 = new Consulta("Terça-feira");
		System.out.println("A consulta é em uma " + data3);

	}

}
