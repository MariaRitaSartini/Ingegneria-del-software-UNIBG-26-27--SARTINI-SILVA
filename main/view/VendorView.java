package view;

import java.util.Scanner;

import logic.Logic;
import model.Categoria;
import model.Commerciante;

public class VendorView implements View{
	
	//ISTANZA LOGICA
	Logic log;

	Commerciante vendor;
	
	
	//COSTRUTTORE
	public VendorView() {
		log=Logic.getInstance();
		vendor=new Commerciante();
	}
	
	//METODO DI REGISTRAZIONE AL SISTEMA
	@Override
	public void register(String name, String surname, String email, String address, String telefono, String  username, String  pw) {
		log.createCommerciante(name, surname, email, address, telefono, username, pw, vendor);
	}
	
	//METODO DI LOG IN AL SISTEMA
	@Override
	public int logIn(String username, String pw) {
		return log.login(username, pw);
	}
	
	//METODO DI APERTURA AREA PERSONALE
	@Override
	public void show() {
		log.getUsername(vendor.id);
		log.getNomeUtente(vendor.id);
		log.getCognome(vendor.id);
		log.getEmailUtente(vendor.id);
		log.getTelefonoUtente(vendor.id);
		log.getDomicilio(vendor.id);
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
	public void showNegozio(){
		log.getNomeNegozio(vendor.id);
		log.getCategoria(vendor.id);
		log.getEmailNegozio(vendor.id);
		log.getTelefonoNegozio(vendor.id);		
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
	public void creaProdotto(){
		
	}

	//METODO DI MODIFICA PRODOTTO
	public void updateProdotto(){
		
	}
	
	//METODO DI ELIMINAZIONE PRODOTTO
	public void deleteProdotto() {}
	
	//METODO DI CREAZIONE CATALOGO
	public void creaCatalogo() {}
	
	
	

}
