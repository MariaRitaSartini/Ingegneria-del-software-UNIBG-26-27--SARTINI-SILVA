package model;

import java.util.HashMap;
import java.util.Map;

import logic.ProdottoLogic;

public class Carrello {
	public Map<Integer, Integer> prodotti;
	
	//ISTANZA DI PRODOTTO LOGIC
	ProdottoLogic pl;
	
	
	//METODO DI CREAZIONE DEL CARRELLO
	public Carrello() {
		this.prodotti=new HashMap<Integer, Integer>();
		pl= ProdottoLogic.getInstance();
	}
	
	//METODO AGGIUNTA PRODOTTO NEL CARRELLO
	public void addToChart(int idProdotto, int quantity) {
		prodotti.put(idProdotto, quantity);
		pl.aggiornaProdotto(idProdotto, quantity, Operazioni.ACQUISTO);
		System.out.println("PRODOTTO "+idProdotto+" AGGIUNTO");
	}
	
	//RIMOZIONE PRODOTTO DAL CARRELLO
	public void removeFromChart(int idProdotto, int quantity) {
		int value=prodotti.get(idProdotto);
		if(value>quantity) {
			//l'utente desidera diminuire il numero di unità da acquistare
			prodotti.put(idProdotto,value-quantity);
			pl.aggiornaProdotto(idProdotto, quantity, Operazioni.RESTOCK);
			System.out.println("PRODOTTO "+idProdotto+" RIMOSSO");
		}else if(value==quantity) {
			//l'utente desidera azzerare il numero di unità da acquistare
			prodotti.remove(idProdotto);
			pl.aggiornaProdotto(idProdotto, quantity, Operazioni.RESTOCK);
			System.out.println("PRODOTTO "+idProdotto+" CANCELLATO DAL CARRELLO");
		}else {
			//l'utente vuole rimuovere più unità di quelle presenti nel carrello
			System.out.println("Inserimento invalido: troppe unità da eliminare.");
		}
	}
	
	//VISUALIZZAZIONE CARRELLO
	public void print() {
		for (Map.Entry<Integer, Integer> elemento : prodotti.entrySet()) {
		    int chiave = elemento.getKey();
		    int valore = elemento.getValue();
		    
		    String nomeArticolo=pl.getNome(chiave);

		    System.out.println("ARTICOLO: " +nomeArticolo+ "               UNITA' " + valore);
		}
	}
	
}
