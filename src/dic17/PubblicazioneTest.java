package dic17;

import java.util.Scanner;
import java.util.ArrayList;

public class PubblicazioneTest {

	public static void main(String[] args) {
		Scanner inputTesti = new Scanner(System.in); //Scanner per i testi
		Scanner inputNumeri = new Scanner(System.in); //Scanner per i numeri 
		ArrayList<Pubblicazione> pubblicazioni = new ArrayList<Pubblicazione>(); //pubblicazioni dell'edicola
		boolean ancora = true; //controllo l'inserimento
		double guadagnoTotale = 0.0; //somma dei guadagni di tutte le pubblicazioni
		
		System.out.println("Benvenuto/a nel gestionale dell'edicola!");
		
		do {
			
			Pubblicazione nuova = new Pubblicazione();
			
			System.out.print("Inserisci il nome della pubblicazione (almeno 3 caratteri)");
			nuova.setNome(inputTesti.nextLine().trim());
			
			System.out.print("Inserisci le copie ricevute (almeno 1): ");
			nuova.setRicevute(inputNumeri.nextInt());
			
			System.out.print("Inserisci il prezzo di copertina: ");
			nuova.setPrezzo(inputNumeri.nextDouble());
			
			System.out.print("Inserisci l'aggio (tra il 5% e il 20%): ");
			nuova.setAggio(inputNumeri.nextDouble());
			
			System.out.print("Inserisci il numero di copie vendute (al massimo " + nuova.getRicevute() + "): " );
			nuova.setVendute(inputNumeri.nextInt());
			
			pubblicazioni.add(nuova);
			
			System.out.print("Vuoi inserire un' altra pubblicazione? (S/N)");
			
			if(!inputTesti.nextLine().toUpperCase().equals("S")) {
				ancora = false;
			}
		} while (ancora);
		
			//riepilogo di chiusura
		System.out.println("--- RIEPILOGO DELLA GIORNATA ---");
		
		for (Pubblicazione p: pubblicazioni) {
			System.out.println(p.getNome() + " ricevute " + p.getRicevute() + ", vendute " + p.getVendute() + ", da rendere " + p.getResi());
			guadagnoTotale += p.getGuadagno(); //aggiorno il totale con il guadagno
		}
			System.out.println("Guadadno netto complessivo: " + Math.round(100*guadagnoTotale)/100.0+ " euro");
			System.out.println("Arrivederci! :) ");
			inputTesti.close();
			inputNumeri.close();
			System.exit(0);	
	} 

}