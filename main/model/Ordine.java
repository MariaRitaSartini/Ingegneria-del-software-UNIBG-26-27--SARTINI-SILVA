package model;

import java.sql.Date;

public class Ordine {
	public int id;
	public Date data;
	public int stato;  
	//0 -> IN ELABORAZIONE
	//1-> ORDINE PRESO IN CARICO
	//2-> ORDINE SPEDITO
	//3-> ORDINE CONSEGNATO
	public String indirizzo;
	public int idCliente;
	public int idNegozio;
	
	//COSTRUTTORE
	public Ordine(int id, Date data, String indirizzo, int idCliente, int idNegozio) {
		this.id=id;
		this.data=data;
		this.stato=0;
		this.indirizzo=indirizzo;
		this.idCliente=idCliente;
		this.idNegozio=idNegozio;
	}
	
	//SETTER DELLO STATO ORDINE
	public void setStato(int newStato) {
		this.stato=newStato;
	}
	
	//SETTER DELL'INDIRIZZO DI CONSEGNA
	public void setAddress(String address) {
		if(this.stato!=3) {
			this.indirizzo=address;
		}
	}
}
