package model;

import java.util.ArrayList;

public class Commerciante extends Utente{
	
	public Negozio myNegozio;

	public Commerciante(String nome, String cognome, String email, String indirizzo, String telefono, int id) {
		super(nome, cognome, email, indirizzo, telefono, id);
		myNegozio=new Negozio(this);
	}
	
	public Commerciante() {
		myNegozio=new Negozio(this);
	}
	
	public void setCommerciante(String nome, String cognome, String email, String indirizzo, String telefono, int id) {
		this.nome=nome;
		this.cognome=cognome;
		this.email=email;
		this.indirizzi=new ArrayList<String>();
		this.indirizzi.add(indirizzo);
		this.telefono=telefono;
		this.id=id;
	}
	
	public void setUsername(String username){
		this.username=username;
	}
	
	public void setPw(String pw) {
	    this.pw=pw;
	}
	
	public void setIdNegozio(int id){
		myNegozio.setId(id);
	}
	
	
}
