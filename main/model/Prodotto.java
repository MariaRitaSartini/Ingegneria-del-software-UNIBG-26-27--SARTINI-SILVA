package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Prodotto implements Observable{
	public int id;
	public String nome;
	public String descrizione;
	public double prezzo;
	public boolean availability;
	public int quantity;
	public int idNegozio;
	
	private List<Observer> observers;
	
	//COSTRUTTORE 
	public Prodotto(int id, String nome, String descrizione, double prezzo, boolean availability, int quantity, int idNegozio) {
		this.id=id;
		this.nome=nome;
		this.descrizione=descrizione;
		this.prezzo=prezzo;
		this.availability=availability;
		this.quantity=quantity;
		this.idNegozio=idNegozio;
		this.observers=new ArrayList<Observer>();
	}
	
	//SET QUANTITY
	public void setQuantity(Operazioni o, int quantity) {
		if(o.equals(Operazioni.ACQUISTO)) {
			this.quantity-=quantity;
			EventoProdotto e= new EventoProdotto(this, "QUANTITA' IN DIMINUZIONE!");
			notify(e);
		}else if(o.equals(Operazioni.RESTOCK)) {
			this.quantity+=quantity;
			EventoProdotto e= new EventoProdotto(this, "PRODOTTO RIFORNITO!");
			notify(e);
		}
	}
	
	public void setId(int id) {
	    this.id = id;
	}

	public void setNome(String nome) {
	    this.nome = nome;
	}

	public void setDescrizione(String descrizione) {
	    this.descrizione = descrizione;
	}

	public void setPrezzo(double prezzo) {
		if(this.prezzo>prezzo) {
			EventoProdotto e=new EventoProdotto(this, "PRODOTTO IN SCONTO!");
			notify(e);
		}
	    this.prezzo = prezzo;
	}

	public void setAvailability(boolean availability) {
		if(availability) {
			EventoProdotto e=new EventoProdotto(this, "PRODOTTO DISPONIBILE!");
			notify(e);
		}
	    this.availability = availability;
	}

	public void setQuantity(int quantity) {
	    this.quantity = quantity;
	}

	public void setIdNegozio(int idNegozio) {
	    this.idNegozio = idNegozio;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	//METODI DI OBSERVABLE

	@Override
	public void addObserver(Observer o) {
		if (!observers.contains(o)) {
	        observers.add(o);
	    }
		
	}

	@Override
	public void removeObserver(Observer o) {
		observers.remove(o);
	}

	@Override
	public void notify(EventoProdotto e) {
		for(Observer o : observers) {
			o.update(e);
		}
		
	}

}
