package dic11;

import java.util.Scanner;

public class Camicia {
	
	// creo un costruttore personalizzato, avente per argomenti tutti i campi che voglio inizializzare
	public Camicia(int camiciaID, String descrizione, char codiceColore, double prezzo, int disponibili, int acquistate) {
		// siccome la classe è incapsulata, il costruttore non può assegnare i valori direttamente ma deve invocare i singoli setter
		setCamiciaID(camiciaID); // questo camiciaID è il 1° argomento del costruttore
		setDescrizione(descrizione); // idem...
		setCodiceColore(codiceColore);
		setPrezzo(prezzo);
		setDisponibili(disponibili);
		setAcquistate(acquistate);
	}
	
	// rigenero il costruttore predefinito, per poter istanziare una Camicia da CamiciaTest
	public Camicia() {}
	
	// campi private perché incapsulati, cioè non accessibili direttamente dall'esterno della classe
	private int camiciaID;
	private String descrizione = "-descrizione mancante-";
	private char codiceColore = 'U'; // R = red, G = green, B = blue, W = white, U = unset
	private double prezzo;
	private int disponibili; // quante camicie ci sono in magazzino di un certo modello
	private int acquistate; // quante camicie si acquistano di un certo modello
	
	Scanner inputTesti = new Scanner(System.in); // Scanner per i testi
	Scanner inputNumeri = new Scanner(System.in); // Scanner per i numeri
	
	// inizio incapsulamento
	public void setCamiciaID(int camiciaID) {
		// metodo setter: sempre void, nome di prassi set+nomeVariabilePrivate, argomento omonimo del campo private
		// regola: ID di 4 cifre
		boolean ancora = true;
		
		do { // do/while perché il controllo va fatto sicuramente almeno una volta
			
			if (camiciaID >= 1000 && camiciaID <= 9999) { // se la regola è rispettata
				this.camiciaID = camiciaID; // assegno l'argomento del metodo al suo private **OMONIMO**
				ancora = false; // regola rispettata, si può uscire dal ciclo
			} else {
				System.out.println("Gli ID devono essere di 4 cifre"); // regola non rispettata, la ribadisco
				System.out.print("Inserisci l'ID: ");
				camiciaID = inputNumeri.nextInt(); // chiedo nuovamente l'ID
			}
			
		} while(ancora);
		
	}
	
	public int getCamiciaID() {
		// metodo getter: sempre tipo di ritorno uguale a quello del private, nome di prassi get+nomeVariabilePrivate, nessun argomento
		return camiciaID; // non uso this perché l'argomento di setCamiciaID() non è visibile da questo metodo
	}
	
	public void setDescrizione(String descrizione) {
		// regola: descrizione di almeno 8 caratteri
		boolean ancora = true;
		
		do {
			
			if (descrizione.length() >= 8) {
				this.descrizione = descrizione;
				ancora = false;
			} else {
				System.out.println("Le descrizioni devono essere di almeno 8 caratteri"); // ribadisco la regola
				System.out.print("Inserisci la descrizione: ");
				descrizione = inputTesti.nextLine(); // chiedo nuovamente la descrizione
			}
			
		} while(ancora);
		
	}
	
	public String getDescrizione() {
		return descrizione;
	}
	
	public void setCodiceColore(char codiceColore) {
		// regola: valori accettati R = red, G = green, B = blue, W = white
		boolean ancora = true;
		
		do {
			
			switch(codiceColore) {
				case 'R':
				case 'G':
				case 'B':
				case 'W':
					this.codiceColore = codiceColore;
					ancora = false;
					break;
				default:
					System.out.println("Sono ammessi soltanto i codici R, G, B, W");
					System.out.print("Inserisci il codice colore: ");
					codiceColore = inputTesti.nextLine().toUpperCase().charAt(0); // non esiste nextChar()!
			}
			
		} while(ancora);
		
	}
	
	public char getCodiceColore() {
		return codiceColore;
	}
	
	public void setPrezzo(double prezzo) {
		// regola: prezzo di almeno 10.0€
		boolean ancora = true;
		
		do {
			
			if (prezzo >= 10.0) {
				this.prezzo = prezzo;
				ancora = false;
			} else {
				System.out.println("I prezzi devono essere di almeno 10,0 euro");
				System.out.print("Inserisci il prezzo: ");
				prezzo = inputNumeri.nextDouble();
			}
			
		} while(ancora);
		
	}
	
	public double getPrezzo() {
		return prezzo;
	}
	
	public void setDisponibili(int disponibili) {
		// regola: quantità > 0
		boolean ancora = true;
		
		do {
			
			if (disponibili > 0) {
				this.disponibili = disponibili;
				ancora = false;
			} else {
				System.out.println("Deve esserci almeno una camicia in vendita");
				System.out.print("Inserisci le camicie disponibili: ");
				disponibili = inputNumeri.nextInt();
			}
			
		} while(ancora);
		
	}
	
	public int getDisponibili() {
		return disponibili;
	}
	
	public void setAcquistate(int acquistate) {
		// regola: non posso acquistare più camicie di quante ce ne sono disponibili
		boolean ancora = true;
		
		do {
			
			if (acquistate > 0 && acquistate <= getDisponibili()) { // occorre il getter perché ogni metodo setter può accedere direttamente soltanto al private di sua competenza, viceversa si ha violazione dell'incapsulamento
				this.acquistate = acquistate;
				ancora = false;
			} else {
				System.out.println("Bisogna acquistare almeno una camicia e al massimo " + getDisponibili() + " camicie");
				System.out.print("Inserisci le camicie acquistate: ");
				acquistate = inputNumeri.nextInt();
			}
			
		} while(ancora);
		
	}
	
	public int getAcquistate() {
		return acquistate;
	}
	// fine incapsulamento
	
	public void display() { // metodo richiamato dall'esterno, devo rispettare l'incapsulamento
		System.out.println("ID della camicia: " + getCamiciaID());
		System.out.println("Descrizione: " + getDescrizione());
		System.out.print("Colore: ");
		
		switch(getCodiceColore()) { // i metodi che fanno un return sono utilizzabili come variabili!
			case 'R': System.out.println("rosso"); break;
			case 'G': System.out.println("verde"); break;
			case 'B': System.out.println("blu"); break;
			case 'W': System.out.println("bianco"); break;
			default: System.out.println("non definito");
		}
		
		System.out.println("Prezzo unitario: " + getPrezzo() + " euro");
		System.out.println("Quantità in magazzino: " + getDisponibili());
		System.out.println("Quantità acquistate: " + getAcquistate());
		System.out.println("Prezzo totale: " + (getAcquistate()*getPrezzo()) + " euro"); // prodotto con l'incapsulamento
	}
	
}