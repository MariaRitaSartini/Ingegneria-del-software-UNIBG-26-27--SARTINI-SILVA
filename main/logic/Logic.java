package logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import model.Carrello;
import model.Categoria;
import model.Cliente;
import model.Commerciante;
import model.Operazioni;
import model.Prodotto;

public class Logic {
	
	//UNICA ISTANZA DELLA CLASSE
	private static Logic instance;
	
	//ISTANZE DELLE LOGICHE
	UtenteLogic ul;
	NegozioLogic nl;
	ProdottoLogic pl;
	OrdineLogic ol;
	DettaglioLogic dl;
	
	//COSTRUTTORE
	private Logic() {
		ul=UtenteLogic.getInstance();
		nl=NegozioLogic.getInstance();
		pl=ProdottoLogic.getInstance();
		ol=OrdineLogic.getInstance();
		dl=DettaglioLogic.getInstance();
	}
	
	//GETTER ISTANZA
	public static Logic getInstance() {
		if(instance==null) {
			instance=new Logic();
		}
		return instance;
	}
	

//----------------------------------------UTENTE LOGIC---------------------------------------------
	//GETTER
    //GET NOME
    public String getNomeUtente(int id) {
    	return ul.getNome(id);
    }
    
  //GET COGNOME
    public String getCognome(int id) {
    	return ul.getCognome(id);
    }
    
  //GET EMAIL
    public String getEmailUtente(int id) {
    	return ul.getEmail(id);
    }
    
  //GET TELEFONO
    public String getTelefonoUtente(int id) {
    	return ul.getTelefono(id);
    }
    
  //GET INDIRIZZO
    public String getDomicilio(int id) {
    	return ul.getDomicilio(id);
    }
    
  //GET USERNAME
    public String getUsername(int id) {
    	return ul.getUsername(id);
    }
    
    //GET PASSWORD
    public String getPw(int id) {
    	return ul.getPw(id);
    }
    
//SETTER
    
 //SET NOME
    public void setNomeUtente(int id, String nuovoNome) {
    	ul.setNome(id, nuovoNome);
    }
    
  //SET COGNOME
    public void setCognome(int id, String nuovoCognome) {
    	ul.setCognome(id, nuovoCognome);
    }
    
  //SET EMAIL
    public void setEmailUtente(int id, String nuovaEmail) {
    	ul.setEmail(id, nuovaEmail);
    }
    
  //SET TELEFONO
    public void setTelefono(int id, String nuovoTelefono) {
    	ul.setTelefono(id, nuovoTelefono);
    }
    
  //SET INDIRIZZO
    public void setDomicilio(int id, String nuovoDomicilio) {
    	ul.setDomicilio(id, nuovoDomicilio);
    }
    
  //SET USERNAME
    public void setUsername(int id, String nuovoUsername) {
    	ul.setUsername(id, nuovoUsername);
    }
    
    //SET PASSWORD
    public void setPw(int id, String nuovaPw) {
    	ul.setPw(id, nuovaPw);
    }
	
	
	//------------------------METODO DI CREAZIONE DEL CLIENTE----------------------------------
	public Cliente createCliente(Cliente c, String name, String surname, String email, String address, String telefono, String username, String pw) {
		return ul.createCliente(c, name, surname, email, address, telefono, username, pw);
	}
	
	
	
	//------------------------METODO DI CREAZIONE DEL COMMERCIANTE-----------------------------
	public Commerciante createCommerciante(String name, String surname, String email, String address, String telefono, String username, String pw, Commerciante c) {
		return ul.createCommerciante(name, surname, email, address, telefono, username, pw, c);		
	}
	
	//-----------------------------METODO DI LOGIN CLIENTE-------------------------------------
	public Cliente loginCliente(String nomeUtente, String password) {
		return ul.loginCliente(nomeUtente, password);
	}
	
	//---------------------------METODO DI LOGIN COMMERCIANTE----------------------------------
	public Commerciante loginCommerciante(String nomeUtente, String password) {
		return ul.loginCommerciante(nomeUtente, password);
	}
	
	//------------------------METODO DI ELIMINAZIONE DELL'UTENTE-------------------------------
	public void eliminaUtente(int idUtente) {
		ul.eliminaUtente(idUtente);
	}
		
	//------------------METODO DI AGGUINTA DEL PRODOTTO AL CARRELLO----------------------------
	public void addToChart(int idProdotto, int quantity, Cliente c) {
		ul.addToChart(idProdotto, quantity, c);
	}
				
	//--------------------METODO DI RIMOZIONE DEL PRODOTTO DAL CARRELLO------------------------
	public void rimuoviProdotto(int idProdotto, int quantity, Cliente c) {
		ul.rimuoviProdotto(idProdotto, quantity, c);
	}
	
	//------------------------METODO DI STAMPA CARRELLO----------------------------------------
	public void printCarrello(Cliente c) {
		ul.printCarrello(c);
	}
	
	//------------------METODO DI AGGIUNTA PRODOTTO PREFERITO----------------------------------
	public void addFavourite(Cliente c, int idProdotto) {
		Prodotto p=pl.getProdotto(idProdotto);
		ul.addFavourite(c, p);
	}
	
	//------------------METODO DI RIMOZIONE PRODOTTO PREFERITO----------------------------------
	public void removeFavourite(Cliente c, int idProdotto) {
		Prodotto p=pl.getProdotto(idProdotto);
		ul.removeFavourite(c, p);
	}
	
//-------------------------------------------------------------------------------------------------
		
//----------------------------------NEGOZIO LOGIC--------------------------------------------------
		//GETTER
		//GET ID 
		public int getIdNegozio(String nome) {
			return nl.getId(nome);
		}
		
		//GET NOME
		public String getNomeNegozio(int id) {
			System.out.println("SONO IN LOGIC PER OTTENERE IL NOME");
			return nl.getNome(id);
		}
		
		//GET CATEGORIA
		public String getCategoria(int id) {
			System.out.println("SONO IN LOGIC PER OTTENERE LA CATEGORIA");
			return nl.getCategoria(id);
		}
		
		//GET EMAIL
		public String getEmailNegozio(int id) {
			System.out.println("SONO IN LOGIC PER OTTENERE L'EMAIL");
			return nl.getEmail(id);
		}
		
		//GET TELEFONO
		public String getTelefonoNegozio(int id) {
			System.out.println("SONO IN LOGIC PER OTTENERE IL TELEFONO");
			return nl.getTelefono(id);
		}
		
		//GET ID_PROPRIETARIO
		public String getProprietario(int id) {
			return nl.getProprietario(id);
		}
		
		
		//SETTER
	    
		 //SET NOME
		    public void setNomeNegozio(int id, String nuovoNome) {
		    	nl.setNome(id, nuovoNome);
		    }
		    
		  //SET CATEGORIA
		    public void setCategoria(int id, Object categoria) {
		    	nl.setCategoria(id, categoria);
		    }
		    
		  //SET EMAIL
		    public void setEmailNegozio(int id, String nuovaEmail) {
		    	nl.setEmail(id, nuovaEmail);
		    }
		    
		  //SET TELEFONO
		    public void setTelefonoNegozio(int id, String nuovoTelefono) {
		    	nl.setTelefono(id, nuovoTelefono);
		    }
		    
		  //SET ID PROPRIETARIO
		    public void setProprietario(int id, int nuovoId) {
		    	nl.setProprietario(id, nuovoId);
				
		    }
		    
		 
		    
		
		
		
		//------------------------METODO DI CREAZIONE DEL NEGOZIO----------------------------------
		public void createNegozio(Commerciante c, String nome, Categoria cat, String email, String telefono) {
			 int idNegozio=nl.createNegozio(c, nome, cat, email, telefono);
			 nl.setIdNegozio(c, idNegozio);
		}
		
		
		//------------------------METODO DI ELIMINAZIONE DEL NEGOZIO-------------------------------
		public void eliminaNegozio(int id) {
			nl.eliminaNegozio(id);
		}
		
		
		//----------------------------METODO DI RICERCA DI UN NEGOZIO------------------------------
		public List<String> ricercaNegozio(String nome) {
			return nl.ricercaNegozio(nome);
		}
			
//-------------------------------------------------------------------------------------------------
		
//-----------------------------------PRODOTTO LOGIC------------------------------------------------
		//GETTER
		
		//GET ID
		public int getIdProdotto(String nome){
			return pl.getId(nome);
		}
		
		//GET NOME
		public String getNomeProdotto(int id) {
			return pl.getNome(id);
		}
		
		//GET DESCRIZIONE
		public String getDescrizione(int id) {
			return pl.getDescrizione(id);
		}
		
		//GET PREZZO
		public double getPrezzo(int id) {
			return pl.getPrezzo(id);
		}
		
		//GET DISPONIBILITA-> METODO isAvailable()
		
		//GET QUANTITA
		public int getQuantity(int id) {
			return pl.getQuantity(id);
		}
		
		//GET ID_NEGOZIO
		public int getIdNeg(int id) {
			return pl.getIdNeg(id);
		}
			
		//SETTER
		//SET NOME
	    public void setNomeProdotto(int id, String nuovoNome) {
	    	pl.setNome(id, nuovoNome);
	    }
	    
	    //SET DESCRIZIONE
	    public void setDescrizione(int id, String nuovaDescrizione) {
	    	pl.setDescrizione(id, nuovaDescrizione);
	    }
	    
	    //SET PREZZO
	    public void setPrezzo(int id, double nuovoPrezzo) {
			pl.setPrezzo(id, nuovoPrezzo);
	    }
	    
	    //SET DISPONIBILITA'
	    public void setAvailability(int id, boolean nuovaAvailability) {
	    	pl.setAvailability(id, nuovaAvailability);
	    }
	    
	    
	    //SET QUANTITA' 
	    public void setQuantity(int id, int nuovaQuantity) {
	    	pl.setQuantity(id, nuovaQuantity);
	    }
		
		
		
		//------------------------METODO DI CREAZIONE DEL PRODOTTO---------------------------------
		public void creaProdotto(int idNegozio, String nome, String descrizione, double prezzo, int quantità) {
			pl.creaProdotto(idNegozio, nome, descrizione, prezzo, quantità);
		}
		
		
		//-----------------------METODO DI ELIMINAZIONE DEL PRODOTTO-------------------------------
		public void eliminaProdotto(int id) {
			pl.eliminaProdotto(id);
		}
		
		
		//---------------------METODO DI CHECK DELLA DISPONIBILITA---------------------------------
		public boolean isAvailable(int id){
			return pl.isAvailable(id);

		}
		
		//----------------------------METODO DI RICERCA DI UN PRODOTTO-----------------------------
		public List<String> ricercaProdotto(String nome) {
			return pl.ricercaProdotto(nome);
		}
		
	 


//-------------------------------------------------------------------------------------------------
		
//---------------------------------ORDINE LOGIC----------------------------------------------------
		
		//GETTER
		
		//GET ID ORDINE
		public int getIdOrdine(int idNegozio) {
			return ol.getId(idNegozio);
		}
		
		//GET DATA
		public Date getDataOrdine(int id) {
			return ol.getData(id);
		}
		
		//GET STATO
		public int getStato(int id) {
			return ol.getStato(id);
		}
		
		//GET INDIRIZZO
		public String getAddress(int id) {
			return ol.getAddress(id);
		}
		
		//GET ID CLIENTE
		public int getCliente(int id) {
			return ol.getCliente(id);
		}
		
		//GET ID NEGOZIO
		public int getNegozio(int id) {
			return ol.getNegozio(id);
		}
		
		//SETTER - IMPLEMENTATI SOLO QUELLI CHE HANNO SENSO
		//SET STATO
	    public void setStato(int id, int nuovoStato) {
	    	ol.setStato(id, nuovoStato);
	    }
	    
	    //SET INDIRIZZO
	    public void setIndirizzo(int id, String nuovoAddress) {
	    	ol.setIndirizzo(id, nuovoAddress);
	    }
	    
		
		//-----------------------METODO DI CREAZIONE DELL'ORDINE---------------------------------------
		public void creaOrdine(Cliente c, int idNegozio) {
			ol.creaOrdine(c, idNegozio, c.indirizzi.get(c.indirizzi.size() - 1));
		}
		
		//-------------------------METODO DI ACQUISTO DI UN CARRELLO-----------------------------------
		public void buyChart(Cliente c, String indirizzo) {
			ol.buyChart(c, indirizzo);
		}		
		
		//-----------------------AGGIORNAMENTO DELLO STATO DI UN ORDINE--------------------------------
		public void aggiornamentoStato(int stato, int idOrdine) {
			ol.aggiornamentoStato(stato, idOrdine);
		}
		
		public void aggiornaConsegna(int idOrdine, String indirizzo) {
			ol.aggiornaIndirizzo(idOrdine, indirizzo);
		}
		
		
	

//-------------------------------------------------------------------------------------------------

//------------------------------------DETTAGLIO LOGIC----------------------------------------------
		//GETTER
		//GET ID PRODOTTO
		public int getIdProdotto(int idOrdine) {
			return dl.getIdProdotto(idOrdine);
		}
		
		//GET QUANTITA'
		public int getQuantity(int idOrdine, int idProdotto) {
			return dl.getQuantity(idOrdine, idProdotto);
		}
		
		//GET PREZZO
		public double getPrezzo(int idOrdine, int idProdotto) {
			return dl.getPrezzo(idOrdine, idProdotto);
		}
		
		
		//-----------------------------------------------------------------------------------------
		//------------------------METODO DI CREAZIONE DEL DETTAGLIO--------------------------------
		//-----------------------------------------------------------------------------------------
		public void creaDettaglio(int idOrdine, int idProdotto, int quantity, double prezzo) {
			dl.creaDettaglio(idOrdine, idProdotto, quantity, prezzo);
		}
			
//-------------------------------------------------------------------------------------------------

//TODO METODO DI STAMPA DA AGGIUNGERE ALLA FINE


}
