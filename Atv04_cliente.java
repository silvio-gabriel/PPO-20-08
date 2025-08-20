package sem2.aula03;

public class Atv04_cliente {

	public static void main(String[] args) {
		
		Cliente cliente1 = new Cliente();
		Cliente cliente2 = new Cliente();
		
	//setting
		
		cliente1.setNome("jose");
		cliente1.setTelefone("15998666900");
		cliente1.setCpf("30391830490");
		cliente1.setRg("38394008590950");
		cliente1.setId(123);
		
		cliente2.setNome("ana");
		cliente2.setTelefone("159999999999");
		cliente2.setCpf("3444495959");
		cliente2.setRg("94994949494");
		cliente2.setId(321);
		
	//amostra
		System.out.println("----- CLIENTE 1 -----");
		System.out.println(cliente1.getNome());
		System.out.println(cliente1.getTelefone());
		System.out.println(cliente1.getCpf());
		System.out.println(cliente1.getRg());
		System.out.println(cliente1.getId());
		
		System.out.println("----- CLIENTE 2 -----");
		System.out.println(cliente2.getNome());
		System.out.println(cliente2.getTelefone());
		System.out.println(cliente2.getCpf());
		System.out.println(cliente2.getRg());
		System.out.println(cliente2.getId());
		

	}

}
