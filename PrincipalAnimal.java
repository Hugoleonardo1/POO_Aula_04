package POO_04_abstract;

public class PrincipalAnimal {

	public static void main(String[] args) {
		
		Lobo objetoLobo = new Lobo("Lobo","Masculino","Cinza");
		Leao objetoLeao = new Leao("Leão","Masculino","Amarelo");
		Tigre objetoTigre = new Tigre("Tigre","Masculino","Listrado");
		Cachorro objetoCachorro = new Cachorro("Cachorro","Masculino","Caramelo");
		Gato objetoGato = new Gato("Gato","Masculino","Preto");
		
		objetoLobo.dormir();
		objetoLobo.caminhar();
		objetoLobo.correr();
		objetoLobo.emitirSom();
		
		System.out.println("----------------------");
		
		objetoLeao.dormir();
		objetoLeao.caminhar();
		objetoLeao.correr();
		objetoLeao.emitirSom();
		
		System.out.println("----------------------");
		
		objetoTigre.dormir();
		objetoTigre.caminhar();
		objetoTigre.correr();
		objetoTigre.emitirSom();
		
		System.out.println("----------------------");

		objetoCachorro.dormir();
		objetoCachorro.caminhar();
		objetoCachorro.correr();
		objetoCachorro.emitirSom();
		
		System.out.println("----------------------");

		objetoGato.dormir();
		objetoGato.caminhar();
		objetoGato.correr();
		objetoGato.emitirSom();
		

		

	}

}
