package sem2.aula03;

public class Atv01_aviao {

	public static void main(String[] args) {
		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();

//setting

		// obj1
		aviao1.setNome("sol amarelo");
		aviao1.setMarca("boeing");
		aviao1.setModelo("737800");
		aviao1.setNumpas(160);
		aviao1.setNumvoo("LA1234");

		// obj2
		aviao2.setNome("aurora azul");
		aviao2.setMarca("airbus");
		aviao2.setModelo("320");
		aviao2.setNumpas(180);
		aviao2.setNumvoo("g320");

		// obj3
		aviao3.setNome("vento sul");
		aviao3.setMarca("embraer");
		aviao3.setModelo("E195");
		aviao3.setNumpas(132);
		aviao3.setNumvoo("AD451");

		// obj4
		aviao4.setNome("serra dourada");
		aviao4.setMarca("ATR");
		aviao4.setModelo("ATR 726");
		aviao4.setNumpas(70);
		aviao4.setNumvoo("TP7659");

		System.out.println("----- AVIÃO 1 -----");
		System.out.println(aviao1.getNome());
		System.out.println(aviao1.getMarca());
		System.out.println(aviao1.getModelo());
		System.out.println(aviao1.getNumpas());
		System.out.println(aviao1.getNumvoo());
		
		System.out.println("----- AVIÃO 2 -----");
		System.out.println(aviao2.getNome());
		System.out.println(aviao2.getMarca());
		System.out.println(aviao2.getModelo());
		System.out.println(aviao2.getNumpas());
		System.out.println(aviao2.getNumvoo());
		
		System.out.println("----- AVIÃO 3 -----");
		System.out.println(aviao3.getNome());
		System.out.println(aviao3.getMarca());
		System.out.println(aviao3.getModelo());
		System.out.println(aviao3.getNumpas());
		System.out.println(aviao3.getNumvoo());
		
		System.out.println("----- AVIÃO 4 -----");
		System.out.println(aviao4.getNome());
		System.out.println(aviao4.getMarca());
		System.out.println(aviao4.getModelo());
		System.out.println(aviao4.getNumpas());
		System.out.println(aviao4.getNumvoo());
	}

}
