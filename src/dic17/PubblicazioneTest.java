package dic17;

import java.util.Scanner;
import java.util.ArrayList;

public class PubblicazioneTest {

	public static void main(String[] args) {
		Scanner inputTesti = new Scanner(System.in); //Scanner per i testi
		Scanner inputNumeri = new Scanner(System.in); //Scanner per i numeri 
		ArrayList<Pubblicazione> pubblicazioni = new ArrayList<Pubblicazione>(); //pubblicazioni dell'edicola
		boolean ancora = true; //controllo l'inserimento
		int scelta; //operazione scelta del menu
		
		System.out.println("Benvenuto/a nel gestionale dell'edicola!");
		
		do {
			
			System.out.println();
			System.out.println("1 - Inserisci una pubblicazione");
			System.out.println("2 - Modifica una pubblicazione");
			System.out.println("3 - Rimuovi una pubblicazione");
			System.out.println("4 - Riepilogo della giornata");
			System.out.println("5 - Chiudi la giornata");
			System.out.print("Scegli l'operazione: ");
			scelta = inputNumeri.nextInt();
			
			switch(scelta) {
			case 1:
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
			
			pubblicazioni.add(nuova); //l'oggetto incapsulato va nell'ArrayList
			System.out.println(nuova.getNome() + " inserita!");
			break;
			
			case 2:
				if (pubblicazioni.size() == 0) {
					System.out.println("Non ci sono pubblicazioni da modificare");
				} else {
					int indice = scegliIndice(pubblicazioni, inputNumeri);
					Pubblicazione daModificare = pubblicazioni.get(indice);
					
					System.out.println("1 - Nome: " + daModificare.getNome());
					System.out.println("2 - Copie ricevute: " + daModificare.getRicevute());
					System.out.println("3 - Prezzo di copertina: " + daModificare.getPrezzo());
					System.out.println("4 - Aggio: " + daModificare.getAggio() + "%");
					System.out.println("5 - Copie vendute: " + daModificare.getVendute());
					System.out.println("0 - Annulla");
					System.out.print("Cosa vuoi modificare? ");
					
					switch(inputNumeri.nextInt()) {
					case 1:
						System.out.print("Inserisci il nuovo nome  (attuale: " + daModificare.getNome() +  "); ");
						daModificare.setNome(inputTesti.nextLine().trim());
						break;
					case 2:
						System.out.print("Inserisci le nuove copie ricevute (attuali: " + daModificare.getRicevute() + "): ");
						daModificare.setRicevute(inputNumeri.nextInt());
						if (daModificare.getVendute() > daModificare.getRicevute()) {
							System.out.println("Le copie vendute sono troppe per le nuove ricevute, reinseriscili");
							System.out.print("Inserisci le copie vendute (al massimo " + daModificare.getRicevute() + "): ");
							daModificare.setVendute(inputNumeri.nextInt());
						}
						break;
					case 3:
						System.out.print("Inserisci il nuovo prezzo (attuale: " + daModificare.getPrezzo() + " euro): ");
						daModificare.setPrezzo(inputNumeri.nextDouble());
					
					break;
					case 4:
						System.out.print("Inserisci il nuovo aggio (attuale: " + daModificare.getAggio() + "% )" );
						daModificare.setAggio(inputNumeri.nextDouble());
						break;
					case 5:
						System.out.print("Inserisci le nuove copie vendute (attuali: " + daModificare.getVendute() + " al massimo " + daModificare.getRicevute() + "): ");
						daModificare.setVendute(inputNumeri.nextInt());
						break;
					case 0:
						System.out.println("Modifica annullata");
						break;
						default: 
							System.out.println("Scelta non valida, nessuna modifica");
				}
				
				System.out.println("Pubblicazione aggiornata:");
				daModificare.display();
					
			}
			break;
			
			case 3:
				if (pubblicazioni.size() == 0) {
					System.out.println("Non ci sono pubblicazioni da rimuovere");
				} else {
					int indice = scegliIndice(pubblicazioni, inputNumeri);
					String nomeDaRimuovere = pubblicazioni.get(indice).getNome();
					System.out.print("Vuoi davvero rimuovere " + nomeDaRimuovere + "? (S/N) ");
					if(inputTesti.nextLine().trim().toUpperCase(). equals("S")) {
						pubblicazioni.remove(indice); //tolgo la pubblicazione dall'ArrayList
						System.out.println(nomeDaRimuovere + " rimossa");
					} else {
						System.out.println("Nessuna rimozione");
					}
				}
					break;
			case 4: 
				riepilogo(pubblicazioni);
				break;
				
			case 5:
				riepilogo(pubblicazioni); //riepilogo di chiusura
				ancora = false;
				break;
				
				default:
					System.out.println("Operazione non valida!");
		}
	} while(ancora);
	
	System.out.println("Buona serata!");
	inputTesti.close();
	inputNumeri.close();
	System.exit(0);
}

public static int scegliIndice(ArrayList<Pubblicazione> pubblicazioni, Scanner inputNumeri) {
	//mostro l'elenco numerato da 1 e chiedo il numero finchè non è valido
	for (int i = 0; i < pubblicazioni.size(); i++ ) {
		System.out.println((i +1) + " - " + pubblicazioni.get(i).getNome());
	}
	
	System.out.print("Scegli il numero della pubblicazione: ");
	int numero = inputNumeri.nextInt();
	
	while (numero < 1 || numero > pubblicazioni.size()) {
		System.out.println("Numero non valido, scegli tra 1 e " + pubblicazioni.size());
		System.out.print("Scegli il numero della pubblicazione: ");
		numero = inputNumeri.nextInt();
	}
	return numero - 1; //l'indice dell'ArrayList parte da 0
}

public static void riepilogo(ArrayList<Pubblicazione> pubblicazioni) {
	double guadagnoTotale = 0.0; //qui si sommano i guadagni di tutte le pubblicazioni
			
		
			//riepilogo di chiusura
		System.out.println("--- RIEPILOGO DELLA GIORNATA ---");
		
		for (Pubblicazione p: pubblicazioni) {
			System.out.println(p.getNome() + " ricevute " + p.getRicevute() + ", vendute " + p.getVendute() + ", da rendere " + p.getResi());
			guadagnoTotale += p.getGuadagno(); //aggiorno il totale con il guadagno
		}
			System.out.println("Guadagno netto complessivo: " + Math.round(100*guadagnoTotale)/100.0+ " euro");
			
	} 

}
