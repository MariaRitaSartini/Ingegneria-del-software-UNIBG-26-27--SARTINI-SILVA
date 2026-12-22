package model;

public class Prodotto {
	public int id;
	public String nome;
	public String descrizione;
	public double prezzo;
	public boolean availability;
	public int quantity;
	public int idNegozio;
	
	//COSTRUTTORE 
	public Prodotto(int id, String nome, String descrizione, double prezzo, boolean availability, int quantity, int idNegozio) {
		this.id=id;
		this.nome=nome;
		this.descrizione=descrizione;
		this.prezzo=prezzo;
		this.availability=availability;
		this.quantity=quantity;
		this.idNegozio=idNegozio;
	}
	
	//SET QUANTITY
	public void setQuantity(Operazioni o, int quantity) {
		if(o.equals(Operazioni.ACQUISTO)) {
			this.quantity-=quantity;
		}else if(o.equals(Operazioni.RESTOCK)) {
			this.quantity+=quantity;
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
	    this.prezzo = prezzo;
	}

	public void setAvailability(boolean availability) {
	    this.availability = availability;
	}

	public void setQuantity(int quantity) {
	    this.quantity = quantity;
	}

	public void setIdNegozio(int idNegozio) {
	    this.idNegozio = idNegozio;
	}
}
