package sem2.aula03;

public class Atv02_animais {
	public static void main(String[] args) {

		Animal bicho1 = new Animal();
		Animal bicho2 = new Animal();
		Animal bicho3 = new Animal();
		Animal bicho4 = new Animal();
		Animal bicho5 = new Animal();
//setting
	// obj1
		bicho1.setNome("mimosa");
		bicho1.setIdade(180);
		bicho1.setTipo("mamifero");
		bicho1.setEspecie("vaca");

	// obj2
		bicho2.setNome("beto");
		bicho2.setIdade(5);
		bicho2.setTipo("mamifero");
		bicho2.setEspecie("bezerro");

	// obj3
		bicho3.setNome("beta");
		bicho3.setIdade(8);
		bicho3.setTipo("mamifero");
		bicho3.setEspecie("cabra");
	// obj4
		bicho4.setNome("saimon");
		bicho4.setIdade(12);
		bicho4.setTipo("mamifero");
		bicho4.setEspecie("coelho");

	// obj5
		bicho5.setNome("cocorico");
		bicho5.setIdade(15);
		bicho5.setTipo("mamifero");
		bicho5.setEspecie("galinha");

// exibição
		
		System.out.println("----- ANIMAIS E INFOS -----");
		System.out.println("----- IDADE EM MESES -----");
		
		System.out.println("----- ANIMAL 1 -----");
		System.out.println(bicho1.getNome());
		System.out.println(bicho1.getEspecie());
		System.out.println(bicho1.getIdade());
		System.out.println(bicho1.getTipo());

		System.out.println("----- ANIMAL 2 -----");
		System.out.println(bicho2.getNome());
		System.out.println(bicho2.getEspecie());
		System.out.println(bicho2.getIdade());
		System.out.println(bicho2.getTipo());

		System.out.println("----- ANIMAL 3 -----");
		System.out.println(bicho3.getNome());
		System.out.println(bicho3.getEspecie());
		System.out.println(bicho3.getIdade());
		System.out.println(bicho3.getTipo());

		System.out.println("----- ANIMAL 4 -----");
		System.out.println(bicho4.getNome());
		System.out.println(bicho4.getEspecie());
		System.out.println(bicho4.getIdade());
		System.out.println(bicho4.getTipo());

		System.out.println("----- ANIMAL 5 -----");
		System.out.println(bicho5.getNome());
		System.out.println(bicho5.getEspecie());
		System.out.println(bicho5.getIdade());
		System.out.println(bicho5.getTipo());

	}

}
