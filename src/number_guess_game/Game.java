package number_guess_game;

import java.util.Random;

public class Game {
	private int tries;
	private int level;
	private int randomNumber;
	
	public Game(){

	}

	public Game(int level){
		this.level = level;
	}
	

	public int getTries() {
		return this.tries;
	}
	public void setTries(int tries) {
		this.tries = tries;
	}
	public int getLevel() {
		return level;
	}
	public void setLevel(int level) {
		this.level = level;
	}
	public int getRandomNumber() {
		return randomNumber;
	}
		
	public int generateRandomNumberByLevel() {
		Random random = new Random();
		
		int randomNumber = -1; 
		if (level == 1) {
			randomNumber  = 1 + random.nextInt(51);
		}else if (level == 2) {
			
			randomNumber  = 1 + random.nextInt(101);
			
		}else {
			
			randomNumber  = 1 + random.nextInt(1001);
		}
		return randomNumber;
	}

	public void setUp() {
		this.randomNumber =  generateRandomNumberByLevel();

		if (level == 1){
			this.tries = 10;
		}
		else if (level == 2){
			this.tries = 5;
		}else{
			this.tries = 10;

		}
	}
	public static void menu() {
		System.out.println("1 Jogar,");
		System.out.println("2 Computador joga");
		System.out.println("3 Estatísticas");
		System.out.println("0 Sair.");
		
	}

	public static void menuLevel() {
		System.out.println("O jogo vai iniciar...");
		System.out.println("Escolha um nivel de dificuldade:");
		System.out.println("1. Easy [1-50] - 10 tentativas:");
		System.out.println("2. Medium [1-100] - 7 tentativas:");
		System.out.println("3. Hard - [1-1000] - 10 tentativas:");
	}
}
