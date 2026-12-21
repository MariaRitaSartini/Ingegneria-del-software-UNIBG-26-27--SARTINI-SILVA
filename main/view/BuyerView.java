package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import logic.Logic;
import model.Cliente;

public class BuyerView implements View{
	
//LOGICA 
	Logic log;
	
	//ISTANZA DEL CLIENTE LOGGATO
	public Cliente client;
	
	
	//COSTRUTTORE
	public BuyerView() {
		log=Logic.getInstance();
		client=new Cliente();
	}
	
	//METODO DI REGISTRAZIONE AL SISTEMA
	@Override
	public void register(String name, String surname,String email, String address, String telefono, String username, String pw) {		
		log.createCliente(this.client, name, surname, email, address, telefono, username, pw);
	}
	
	//METODO DI LOG IN AL SISTEMA
	@Override
	public int logIn(String username, String pw) {
		return log.login(username, pw);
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
		this.client.myChart.print();
	}
	
	//METODO di ACQUISTO del CARRELLO
	public void buyChart() {
		log.buyChart(client);
	}

}
