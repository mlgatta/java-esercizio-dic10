package esdic10;

import java.util.Scanner;

public class Cellulare {
	
	// variabili globali private non inizializzate
	private double creditoDisponibile;
	private int chiamateEffettuate;
	private double tariffa;
	
	Scanner input = new Scanner(System.in); // acquisisco i valori delle diverse variabili tramite input
	
	public void avviaMenu() {
		int sceltaComando;
		boolean acceso = true;
		
		// per il metodo avviaMenu() iniziale uso il ciclo do/while perché il primo menu deve essere eseguito sempre almeno una volta all'accensione del telefono
		do {
			System.out.println("\n--- MENU CELLULARE ---");
			System.out.println("\n1 Ricarica");
			System.out.println("2 Imposta tariffa");
			System.out.println("3 Chiama");
			System.out.println("4 Credito");
			System.out.println("5 Contatore chiamate");
			System.out.println("6 Azzera chiamate");
			System.out.println("7 Spegni");
			System.out.println("\nScelta: ");
			
			sceltaComando = input.nextInt();
			input.nextLine();
			
			switch (sceltaComando) {
				case 1:
					ricarica();
					break;
				case 2:
					impostaTariffa();
					break;
				case 3:
					chiama();
					break;
				case 4:
					mostraCredito();
					break;
				case 5:
					mostraChiamate();
					break;
				case 6:
					azzeraChiamate();
					break;
				case 7:
					acceso = spegni();
					break;
				default:
					System.out.println("Notifica: Scelta non valida");
			}
		} while (acceso);
	}
	
	// case 1: metodo ricarica()
	public void ricarica() {
		System.out.println("Ricarica di 5, 10 o 25€: ");
		int importo = input.nextInt(); // inserisco il valore della ricarica e lo salvo in importo
		input.nextLine();
		
		if (importo == 5 || importo == 10 || importo == 25) { // se l'importo della ricarica è uno dei tre accettabili
			creditoDisponibile += importo; // sommo l'importo della ricarica alla variabile creditoDisponibile
			System.out.println("SMS: Ricarica effettuata. Credito attuale: " + creditoDisponibile + "€.");
		} else { // altrimenti
			System.out.println("SMS: Importo inserito non valido. Si accettano ricariche solo da 5, 10 o 25€."); // messaggio di errore, importo non valido
		}
	}
	
	// case 2: metodo impostaTariffa()
	public void impostaTariffa() {
		System.out.println("Notifica: Trovata nuova scheda SIM inserita. Nuova tariffa (cent/min): ");
		tariffa = input.nextDouble(); // inserisco il valore del piano tariffario e lo salvo in tariffa
		input.nextLine();
		System.out.println("SMS: Tariffa impostata a " + tariffa + "cent/min.");
	}
	
	// case 3: metodo chiama()
	public void chiama() {
		if (creditoDisponibile <= 0 || tariffa <= 0) { // se il credito disponibile o la tariffa sono <= 0
			System.out.println("SMS: Impossibile chiamare. Controlla il tuo credito residuo e/o la tua tariffa base."); // messaggio di errore, impossibile chiamare
			return;
		}
		
		System.out.println("Digita il numero che vuoi chiamare: ");
		String numero = input.nextLine(); // inserisco il numero da comporre e salvo il valore in numero
		
		System.out.println("Durata in minuti: ");
		int durata = input.nextInt(); // inserisco i minuti della telefonata e salvo il valore in durata
		input.nextLine();
		
		double costoTelefonata = (durata * tariffa) / 100.0; // calcolo il costo della telefonata in base alla tariffa
		System.out.println("Il costo della telefonata è: " + costoTelefonata + "€.");
		chiamateEffettuate++; // incremento chiamateEffettuate
		
		if (creditoDisponibile >= costoTelefonata) { // se il credito disponibile è >= al costo della telefonata
			creditoDisponibile -= costoTelefonata; // costo della telefonata defalcato dal credito
			System.out.println("SMS: Chiamata verso " + numero + " terminata. Credito residuo: " + creditoDisponibile + "€."); // messaggio chiamata terminata e visualizzazione del credito residuo pari a 0
		} else if (creditoDisponibile < costoTelefonata) { // se creditoDiponibile < del costo della telefonata)
			creditoDisponibile = 0;
			System.out.println("SMS: Credito insufficiente. Chiamata verso " + numero + " interrotta, conteggiat e credito azzerato. Credito residuo: " + creditoDisponibile + "€."); // messaggio credito insufficiente chiamata interrotta e visualizzazione del credito residuo azzerato
		} else { // altrimenti (se il credito disponibile è = 0)
			creditoDisponibile = 0;
			System.out.println("SMS: Credito insufficiente. Credito residuo: " + creditoDisponibile + "€."); // messaggio credito insufficiente e visualizzazione del credito residuo pari a 0
		}
	}
	
	// case 4: metodo mostraCredito()
	public void mostraCredito() {
		System.out.println("SMS: Il tuo credito disponibile è: " + creditoDisponibile + "€."); // stampo il credito disponibile
	}
	
	// case 5: metodo mostraChiamate()
	public void mostraChiamate() {
		System.out.println("SMS: Chiamate effettuate: " + chiamateEffettuate); // stampo il numero delle chiamate effettuate
	}
	
	// case 6: metodo azzeraChiamate()
	public void azzeraChiamate() {
		chiamateEffettuate = 0; // porto la variabile chiamateEffettuate a 0
		System.out.println("SMS: Contatore chiamate azzerato. Le tue chiamate effettuate sono ora " + chiamateEffettuate + "."); // messaggio di conferma del contatore delle chiamate effettuate azzerato
	}
	
	// case 7: metodo spegni()
	public boolean spegni() {
		System.out.println("Vuoi davvero spegnere il telefono? (si/no)"); // messaggio di avviso per chiedere conferma se veramente vuoi spegnere il telefono
		String conferma = input.nextLine();
		
		if (conferma.equals("si")) { // se digito si, quindi se confermo
			System.out.println("Il telefono si sta spegnendo..."); // messaggio di ulteriore conferma che il telefono si sta spegnendo
			return false; // il telefono non è più acceso -> esce dal ciclo do while iniziale
		} else { // altrimenti
			//boolean acceso = true;
			System.out.println("Operazione annullata, il telefono rimarrà acceso.");
			return true; // il telefono rimane acceso -> torna al menu iniziale
		}
	}
}
