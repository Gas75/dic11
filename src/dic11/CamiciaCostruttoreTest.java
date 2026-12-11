package dic11;

import java.util.Scanner;

public class CamiciaCostruttoreTest {

	public static void main(String[] args) {
		// non posso istanziare col costruttore personalizzato se prima non ho gli argomenti da passargli
		Scanner input = new Scanner(System.in);
		System.out.print("Inserisci l'ID della camicia (4 cifre): ");
		int id = input.nextInt(); // devo salvare i singoli input per inviarli tutti assieme nel costruttore
		input.nextLine(); // smaltisco l'invio nel buffer
		System.out.print("Inserisci la descrizione (almeno 8 caratteri): ");
		String de = input.nextLine();
		System.out.print("Inserisci il codice colore (R = red, G = green, B = blue, W = white): ");
		char cc = input.nextLine().toUpperCase().charAt(0);
		System.out.print("Inserisci il prezzo unitario (maggiore di 10,0, decimali con la virgola): ");
		double pu = input.nextDouble();
		System.out.print("Inserisci le quantità in magazzino (almeno 1): ");
		int qm = input.nextInt();
		System.out.print("Inserisci le quantità acquistate (almeno 1, al massimo tutte quelle disponibili: "); // non esistendo ancora l'oggetto di tipo Camicia, non esiste ancora getDisponibili()
		int qa = input.nextInt();
		
		// ora posso istanziare un oggetto di tipo Camicia
		Camicia miaCamicia = new Camicia(id, de, cc, pu, qm, qa); // occhio all'ordine esatto degli argomenti!
		
		miaCamicia.display();
		input.close();
		System.exit(0);
	}

}