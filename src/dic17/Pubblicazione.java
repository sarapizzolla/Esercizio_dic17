package dic17;

import java.util.Scanner;

public class Pubblicazione {
	
	private String nome = "-nome mancante-";
	private int ricevute;
	private double prezzo;
	private double aggio;
	private int vendute;
	
	Scanner inputTesti = new Scanner(System.in); //Scanner per i testi
	Scanner inputNumeri = new Scanner(System.in); //Scanner per i numeri
	
	//inizio incapsulamento
	public void setNome(String nome) {
		//regola: almeno 3 caratteri
		 boolean ancora = true;
		 
		 do {
			 if (nome.trim().length() >= 3) {
				 this.nome = nome.trim();
				 ancora = false;
			 } else {
				 System.out.println("Il nome deve essere almeno di 3 caratteri");
				 System.out.print("Inserisci il nome: ");
				 nome = inputTesti.nextLine();
			 }
		 } while (ancora);
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setRicevute( int ricevute) {
		//regola: almeno 1 copia rivevuta
		boolean ancora = true;
		
		do {
			if (ricevute >= 1) {
				this.ricevute = ricevute;
					ancora = false;
			} else {
				System.out.println("Le copie ricevute devono essere almeno 1");
				System.out.print("Inserisci le copie ricevute: ");
				ricevute = inputNumeri.nextInt();
				
			}
		} while (ancora);
	}
	public int getRicevute() {
		return ricevute;
	}
	
	public void setPrezzo(double prezzo) {
		//regola: prezzo maggiore di 0
		boolean ancora = true;
		
		do {
			if (prezzo > 0) {
				this.prezzo = prezzo;
				ancora = false;
			} else {
				System.out.println("Il prezzo deve essere maggiore di 0 euro");
				System.out.print("Inserisci il prezzo: ");
				prezzo = inputNumeri.nextDouble();
			}
		} while (ancora);
	}
	
	public double getPrezzo() {
		return prezzo;
	}
	
	public void setAggio(double aggio) {
		//regola: aggio tra il 5% e il 20%
		boolean ancora = true;
		
		do {
			if (aggio >= 5 && aggio <= 20) {
				this.aggio = aggio;
				ancora = false;
			} else {
				System.out.println("L'aggio deve essere tra il 5% e il 20%");
				System.out.print("Inserisci l'aggio: ");
				aggio = inputNumeri.nextDouble();
			}
		} while (ancora);
	}
	
	public double getAggio() {
		return aggio;
	}
	
	public void setVendute(int vendute) {
		//regola: da 0 copie fino al massimo delle copie ricevute
		boolean ancora = true;
		
		do {
			if (vendute >= 0 && vendute <= getRicevute()) {
				this.vendute = vendute;
				ancora = false;
			} else {
				System.out.println("Le copie vendute devono essere tra 0 e " + getRicevute());
				System.out.print("Inserisci le copie vendute: ");
				vendute = inputNumeri.nextInt();
			}
		} while (ancora);
	}
	
	public int getVendute() {
		return vendute;
	}
	//fine incapsulamento
	
	public int getResi() {
		//il reso viene calcolatp dal programma: ricevute meno vendute
		return getRicevute() - getVendute();
	}
	
	public double getGuadagno() {
		//guadagno dell'edicolante : copie vendute per l'aggio su ogni copia 
		return getVendute() * getPrezzo() * getAggio() / 100;
	}
	
	public void display() { 
		System.out.println("Nome: " + getNome());
		System.out.println("copie ricevute: " + getRicevute());
		System.out.println("Prezzo di copertina: " + getPrezzo() + " euro");
		System.out.println("Aggio: " + getAggio() + "%");
		System.out.println("Copie vendute: " + getVendute());
		System.out.println("Copie da rendere: " + getResi());
		
	}
}
