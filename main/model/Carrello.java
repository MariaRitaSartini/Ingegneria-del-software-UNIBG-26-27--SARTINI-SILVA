package model;

import java.util.HashMap;
import java.util.Map;

import logic.ProdottoLogic;

public class Carrello {
	public Map<Integer, Integer> prodotti;
	
	
	//METODO DI CREAZIONE DEL CARRELLO
	public Carrello() {
		this.prodotti=new HashMap<Integer, Integer>();
	}
	
	//METODO AGGIUNTA PRODOTTO NEL CARRELLO
	public void addToChart(int idProdotto, int quantity) {
		prodotti.put(idProdotto, quantity);
		System.out.println("PRODOTTO "+idProdotto+" AGGIUNTO");
	}
	
	//RIMOZIONE PRODOTTO DAL CARRELLO
	public void removeFromChart(int idProdotto, int quantity) {
		int value=prodotti.get(idProdotto);
		if(value>quantity) {
			//l'utente desidera diminuire il numero di unità da acquistare
			prodotti.put(idProdotto,value-quantity);
			System.out.println("PRODOTTO "+idProdotto+" RIMOSSO");
		}else if(value==quantity) {
			//l'utente desidera azzerare il numero di unità da acquistare
			prodotti.remove(idProdotto);
			System.out.println("PRODOTTO "+idProdotto+" CANCELLATO DAL CARRELLO");
		}else {
			//l'utente vuole rimuovere più unità di quelle presenti nel carrello
			System.out.println("Inserimento invalido: troppe unità da eliminare.");
		}
	}
	
	
	
}
