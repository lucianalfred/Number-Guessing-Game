package number_guess_game;
import java.util.Random;
import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int choice;
		
		int partidas = 0;
		int acertos = 0;
		
		int tentativasAltas = 0;
		int tentativasBaixas = 0;
		
		do {
			Game.menu();
			choice = scanner.nextInt();
			
			switch(choice){
				case 1:
					Game.menuLevel();
					int level = scanner.nextInt();
					System.out.println("Vamos jogar...");
					
					Game game =  new Game(level);
					game.setUp();
					
					
					
					partidas++;
					
					for(int i = 1; i <= game.getTries(); i++){
						System.out.println(i + " tentativa de "+game.getTries());
						System.out.print("Escolha um numero: ");
						int number = scanner.nextInt();

						if (number < game.getRandomNumber()){
							System.out.println("Numero muito baixo!");
							tentativasBaixas++;
						}else if (number > game.getRandomNumber()){
							System.out.println("Numero muito alto");
							tentativasAltas++;
						}else{
							System.out.println("Voce venceu!");
							acertos++;
							break;
						}
					}
					break;
				case 2:
					
					System.out.println("O computador Vai jogar...");
					game = new Game();
					game.setLevel(3);
					game.setUp();
					
					
					
					partidas++;
					Random random = new Random();
					int number = 1 + random.nextInt(1000);
					int left = 0;
					int right = 1000;
					for(int i = 1; i <= game.getTries() && left <= right; i++){

						System.out.println(i + " tentativa de "+game.getTries());
						System.out.print("Escolheu o numero... ");
						
						number = left + (right - left)/2;

						System.out.println(number);	
						if (number < game.getRandomNumber()){
							System.out.println("Numero muito baixo!");
							tentativasBaixas++;
							left = number + 1;
						}else if (number > game.getRandomNumber()){
							System.out.println("Numero muito alto");
							tentativasAltas++;
							right = number - 1;
						}else{
							System.out.println("Voce venceu!");
							acertos++;
							break;
						}
					}

					break;
				case 3:
					System.out.println("Estatisticas do jogos: ");
					if (partidas != 0) {
						System.out.println("Taxa de acertos: " + ((acertos / partidas) * 100));
						System.out.println("Taxa de erros: " + (((tentativasAltas + tentativasBaixas) / partidas) * 100));
					}
					System.out.println("Tentativas de valores altos: "+tentativasAltas);
					System.out.println("Tentativas de valores baixo: "+tentativasBaixas);
					
;					break;

			}				
			
				
		}while(choice != 0);
		
		
	}
}
