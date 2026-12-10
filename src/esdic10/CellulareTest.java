package esdic10;

import java.util.Scanner;

public class CellulareTest {

	public static void main(String[] args) {
		
		Cellulare mioCellulare = new Cellulare();
		Scanner input = new Scanner(System.in);
		mioCellulare.avviaMenu();
		
		input.close();
		System.exit(0);

	}

}
