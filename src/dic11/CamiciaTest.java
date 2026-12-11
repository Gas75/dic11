package dic11;

import java.util.Scanner;

public class CamiciaTest {

	public static void main(String[] args) {
		Camicia miaCamicia = new Camicia();
		Scanner inputTesti = new Scanner(System.in);
		Scanner inputNumeri = new Scanner(System.in);
		
		// inizializzazione di miaCamicia
		System.out.print("Inserisci l'ID della camicia (4 cifre): "); // le regole vanno presentate sempre prima dell'input
		miaCamicia.setCamiciaID(inputNumeri.nextInt()); // main() invoca setCamiciaID(), che invoca nextInt()
		
		System.out.print("Inserisci la descrizione (almeno 8 caratteri): ");
		miaCamicia.setDescrizione(inputTesti.nextLine());
		
		System.out.print("Inserisci il codice colore (R = red, G = green, B = blue, W = white): ");
		miaCamicia.setCodiceColore(inputTesti.nextLine().toUpperCase().charAt(0)); // non esiste nextChar()
		
		System.out.print("Inserisci il prezzo unitario (maggiore di 10,0, decimali con la virgola): ");
		miaCamicia.setPrezzo(inputNumeri.nextDouble());
		
		System.out.print("Inserisci le quantità in magazzino (almeno 1): ");
		miaCamicia.setDisponibili(inputNumeri.nextInt());
		
		System.out.print("Inserisci le quantità acquistate (almeno 1, al massimo " + miaCamicia.getDisponibili() + "): ");
		miaCamicia.setAcquistate(inputNumeri.nextInt());
		
		miaCamicia.display();
		inputTesti.close();
		inputNumeri.close();
		System.exit(0);
	}

}