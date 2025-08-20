package sem2.aula03;

public class Exem01_tommessi {
	public static void main(String[] args) {
		// criação objetos
		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();

		// objeto 1
		pessoa1.setNome("Tom Cruise");
		pessoa1.setIdade(60);
		pessoa1.setEndereco("California, USA");
		pessoa1.setProfissao("ator");

		// objeto 2
		pessoa2.setNome("Messi");
		pessoa2.setIdade(35);
		pessoa2.setEndereco("Miami, USA");
		pessoa2.setProfissao("jogador de futebol");
		
		//usando get() pra apresentar os objetos
		
		//objeto 1
		System.out.println("----- OBJETO 1 -----");
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissao());
		
		//objeto 2
		System.out.println("----- OBJETO 2 -----");
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissao());
	
	}

}
