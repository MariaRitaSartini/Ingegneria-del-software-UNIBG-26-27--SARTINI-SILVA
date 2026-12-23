package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import logic.Logic;
import model.Cliente;
import model.Prodotto;

public class BuyerView implements View{
	
//LOGICA 
	Logic log;
	
	//ISTANZA DEL CLIENTE LOGGATO
	public Cliente client;  //-> viene creato nella logica utente
	
	
	//COSTRUTTORE
	public BuyerView() {
		log=Logic.getInstance();
	}
	
	//METODO DI REGISTRAZIONE AL SISTEMA
	@Override
	public void register(String name, String surname,String email, String address, String telefono, String username, String pw) {		
		this.client= log.createCliente(this.client, name, surname, email, address, telefono, username, pw);
	}
	
	@Override
	public void logIn(String username, String pw) {
		// TODO Auto-generated method stub
	}

	
	//METODO DI LOG IN AL SISTEMA PER CLIENTE
	public Cliente loginCliente(String username, String pw) {
		this.client=log.loginCliente(username, pw);
		return this.client;
	}
	
	//METODO DI APERTURA AREA PERSONALE
	@Override
	public List<String> show() {
		List<String> results=new ArrayList<String>();
		results.add(log.getUsername(client.id));
		results.add(log.getNomeUtente(client.id));
		results.add(log.getCognome(client.id));
		results.add(log.getEmailUtente(client.id));
		results.add(log.getTelefonoUtente(client.id));
		results.add(log.getDomicilio(client.id));
		return results;
	}

	//METODO MODIFICA AREA PERSONALE
	@Override
	public void update(int option, String newData) {
		if(option==1) {
			log.setNomeUtente(client.id, newData);
		}else if(option==2) {
			log.setCognome(client.id, newData);
		}else if(option==3) {
			log.setEmailUtente(client.id, newData);
		}else if(option==4) {
			log.setTelefono(client.id, newData);
		}else if(option==5) {
			log.setDomicilio(client.id, newData);
		}else if(option==6) {
			log.setUsername(client.id, newData);
		}
	}
	
	//METODO DI ELIMINAZIONE UTENTE
	@Override
	public void delete() {
		log.eliminaUtente(client.id);
	}
	
	//METODO DI RICERCA PRODOTTO
	public List<String> ricercaProdotto(String nomeProdotto) {
		return log.ricercaProdotto(nomeProdotto);
		
	}
	
	//METODO DI RICERCA NEGOZIO
	public List<String> ricercaNegozio(String nomeNegozio) {
		return log.ricercaNegozio(nomeNegozio);
	}
	
	
	
	//METODO DI AGGIUNTA PRODOTTO al CARRELLO
	public void aggiungiProdotto(int idProdotto, int quantity) {
			log.addToChart(idProdotto, quantity, this.client);
	}

	
	//TODO: IMPLEMENTARE E DEBUGGARE DA QUI IN POI
	
	//METODO di RIMOZIONE PRODOTTO DAL CARRELLO
	public void rimuoviProdotto(int idProdotto, int quantity) {
		log.rimuoviProdotto(idProdotto, quantity, this.client);
	}
	
	//METODO di VISUALIZZAZIONE CARRELLO
	public void showCart() {
		log.printCarrello(client);
	}
	
	//METODO di ACQUISTO del CARRELLO
	public void buyChart(String indirizzo) {
		log.buyChart(client, indirizzo);
	}
	
	//METODO DI MODIFICA INDIRIZZO ORDINE
	public void modificaIndirizzoOrdine(int idOrdine, String nuovoIndirizzo) {
	    if (log.getCliente(idOrdine) != client.id) {
	        throw new IllegalArgumentException("Ordine non trovato");
	    }
	    log.setIndirizzo(idOrdine, nuovoIndirizzo);
	}
	
	//GETTER DEGLI INDIRIZZI REGISTRATI DALL'UTENTE
	public List<String> getIndirizzi() {
	    return client.indirizzi; // adatta al nome vero del campo con la lista di indirizzi
	}
	
	//METODO AGGIUNTA PREFERITI
	public void addFavourite(int idProdotto) {
		log.addFavourite(client, idProdotto);
	}
	
	//METODO RIMOZIONE PREFERITI
	public void removeFavourite(int idProdotto) {
		log.removeFavourite(client, idProdotto);
	}
	
}
