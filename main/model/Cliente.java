package model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Utente implements Observer{
	

	public List<Prodotto> preferiti;
	
	//ISTANZA DEL CARRELLO
	public Carrello myChart;

	public Cliente(String nome, String cognome, String email, String indirizzo, String telefono, int id) {
		super(nome, cognome, email, indirizzo, telefono, id);
		myChart=new Carrello();
		this.indirizzi=new ArrayList<String>();
		this.preferiti=new ArrayList<Prodotto>();
	}
	
	public Cliente() {
		myChart= new Carrello();
		this.indirizzi=new ArrayList<String>();
		this.preferiti=new ArrayList<Prodotto>();
	}
	
	public void setCliente(String nome, String cognome, String email, String indirizzo, String telefono, int id) {
		this.nome=nome;
		this.cognome=cognome;
		this.email=email;
		this.indirizzi.add(indirizzo);
		this.telefono=telefono;
		this.id=id;
		this.preferiti=new ArrayList<Prodotto>();
	}
	
	public void setUsername(String username){
		this.username=username;
	}
	
	public void setPw(String pw) {
		this.pw=pw;
	}
	

	public void setId(int id) {
	    this.id = id;
	}
	
	//AGGIUNTA PRODOTTO AI PREFERITI
	public void addFavourite(Prodotto p) {
		this.preferiti.add(p);
		p.addObserver(this);
	}
		
	//RIMUOVI PRODOTTO DAI PREFERITI
	public void removeFavourite(Prodotto p) {
		p.removeObserver(this);
		for(int i=0; i<preferiti.size(); i++) {
			if(preferiti.get(i).equals(p)) {
				this.preferiti.remove(i);
				break;
			}
		}
	}
		
	//METODO OBSERVER
	@Override
	public void update(EventoProdotto e) {
		System.out.println("Ciao " + nome + ", " + e.prodotto.getNome()
                + ": " + e.messaggio);
	}

}
