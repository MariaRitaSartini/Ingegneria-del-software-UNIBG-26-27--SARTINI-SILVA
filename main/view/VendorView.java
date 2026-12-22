package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import logic.Logic;
import model.Categoria;
import model.Commerciante;

public class VendorView implements View{
	
	//ISTANZA LOGICA
	Logic log;

	Commerciante vendor; //creato nella utente logic
	
	
	//COSTRUTTORE
	public VendorView() {
		log=Logic.getInstance();
	}
	
	//METODO DI REGISTRAZIONE AL SISTEMA
	@Override
	public void register(String name, String surname, String email, String address, String telefono, String  username, String  pw) {
		this.vendor= log.createCommerciante(name, surname, email, address, telefono, username, pw, vendor);
	}
	
	//METODO DI LOG IN AL SISTEMA
	@Override
	public void logIn(String username, String pw) {
	}
	
	//METODO DI LOG IN COMMERCIANTE
	public Commerciante loginCommerciante(String username, String pw) {
		this.vendor=log.loginCommerciante(username, pw);
		return this.vendor;
	}
	
	
	//METODO DI APERTURA AREA PERSONALE
	@Override
	public List<String> show() {
		List<String> results=new ArrayList<String>();
		results.add(log.getUsername(vendor.id));
		results.add(log.getNomeUtente(vendor.id));
		results.add(log.getCognome(vendor.id));
		results.add(log.getEmailUtente(vendor.id));
		results.add(log.getTelefonoUtente(vendor.id));
		results.add(log.getDomicilio(vendor.id));
		return results;
	}

	//METODO MODIFICA AREA PERSONALE
	@Override
	public void update(int option, String newData) {
		if(option==1) {
			log.setNomeUtente(vendor.id, newData);
		}else if(option==2) {
			log.setCognome(vendor.id, newData);
		}else if(option==3) {
			log.setEmailUtente(vendor.id, newData);
		}else if(option==4) {
			log.setTelefono(vendor.id, newData);
		}else if(option==5) {
			log.setDomicilio(vendor.id, newData);
		}else if(option==6) {
			log.setUsername(vendor.id, newData);
		}
	}
	
	//METODO DI ELIMINAZIONE UTENTE
	@Override
	public void delete() {
		log.eliminaUtente(vendor.id);
	}
	
	//METODO CREAZIONE NEGOZIO
	public void createNegozio(String nameNegozio, Categoria categoria, String emailNegozio, String telefonoNegozio){		
		log.createNegozio(vendor, nameNegozio, categoria, emailNegozio, telefonoNegozio);
		
	}

	//METODO DI SHOW AREA NEGOZIO
	public List<String> showNegozio(){
		System.out.println("SONO IN SHOW NEGOZIO VENDOR VIEW");
		List<String> results=new ArrayList<String>();
		results.add(log.getNomeNegozio(vendor.myNegozio.id));
		results.add(log.getCategoria(vendor.myNegozio.id));
		results.add(log.getEmailNegozio(vendor.myNegozio.id));
		results.add(log.getTelefonoNegozio(vendor.myNegozio.id));
		
		return results;
	}

	//METODO DI MODIFICA NEGOZIO
	public void modificaNegozio(int option, Object newData){
		if(option==1) {
			log.setNomeNegozio(vendor.myNegozio.id, newData.toString());
		}else if(option==2) {
			log.setCategoria(vendor.myNegozio.id, newData);
		}else if(option==3) {
			log.setEmailNegozio(vendor.myNegozio.id, newData.toString());
		}else if(option==4) {
			log.setTelefonoNegozio(vendor.myNegozio.id, newData.toString());
		}
	}

	//METODO DI ELIMINAZIONE NEGOZIO
	public void eliminaNegozio(){
		log.eliminaNegozio(vendor.myNegozio.id);
	}

	//METODO DI CREAZIONE PRODOTTO
	public void creaProdotto(int idNegozio, String nome, String descrizione, double prezzo, int quantità){
		log.creaProdotto(idNegozio, nome, descrizione, prezzo, quantità);
		
	}

	//METODO DI MODIFICA PRODOTTO
	public void updateProdotto(int option, int idProdotto, Object newData){
		if(option==1) {
			log.setNomeProdotto(idProdotto, newData.toString());
		}else if(option==2) {
			log.setDescrizione(idProdotto, newData.toString());
		}else if(option==3) {
			double newPrezzo=(double) newData;
			log.setPrezzo(idProdotto, newPrezzo);
		}else if(option==4) {
			int newQ=(int) newData;
			log.setQuantity(idProdotto, newQ);
		}
	}
	
	//METODO DI ELIMINAZIONE PRODOTTO
	public void deleteProdotto(int idProdotto) {
		log.eliminaProdotto(idProdotto);
	}

	public void aggiornaStatoOrdine(int idOrdine, int stato) {
	    if (vendor.myNegozio == null) {
	        throw new IllegalStateException("Non hai ancora un negozio");
	    }
	    if (log.getNegozio(idOrdine) != vendor.myNegozio.id) {
	        throw new IllegalArgumentException("Ordine non trovato nel tuo negozio");
	    }
	    log.aggiornamentoStato(stato, idOrdine);
	}
	
	
	//METODO DI CREAZIONE CATALOGO
	public void creaCatalogo() {}
	
	
	

}
