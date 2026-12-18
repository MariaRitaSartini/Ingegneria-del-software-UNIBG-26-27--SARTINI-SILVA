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
	public void register() {
		String name;
		String surname;
		String email;
		String address;
		String telefono;
		String username;
		String pw;
		
		System.out.println("inserisci nome");
		name = new Scanner(System.in).nextLine();
		
		System.out.println("inserisci cognome");
		surname = new Scanner(System.in).nextLine();
		
		System.out.println("inserisci email");
		email = new Scanner(System.in).nextLine();
		
		System.out.println("inserisci indirizzo");
		address = new Scanner(System.in).nextLine();
		
		System.out.println("inserisci telefono");
		telefono = new Scanner(System.in).nextLine();
		
		System.out.println("inserisci username");
		username = new Scanner(System.in).nextLine();
		
		System.out.println("inserisci password");
		pw = new Scanner(System.in).nextLine();
		
		log.createCommerciante(name, surname, email, address, telefono, username, pw, vendor);
		
	}
	
	//METODO DI LOG IN AL SISTEMA
	@Override
	public void logIn() {
		
		String username, pw;
		System.out.println("inserisci username");
		username = new Scanner(System.in).nextLine();
		
		System.out.println("inserisci password");
		pw = new Scanner(System.in).nextLine();
		int answer=log.login(username, pw);
		if(answer==-1) {
			System.out.println("Password inesatta");
		}else if(answer==-2) {
			System.out.println("Utente non trovato, procedi alla registrazione");
		}else if(answer==-3) {
			System.out.println("Errore lettura database");
		}else {
			this.vendor.id=answer;
			System.out.println("Il tuo id è: "+answer);
		}
		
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
	public void update() {
		System.out.println("Cosa vuoi modificare?: 1-nome, 2-cognome, 3-email, 4-telefono, 5-domicilio, 6-username");
		int feedback = new Scanner(System.in).nextInt();
		if(feedback==1) {
			System.out.println("Inserisci nuovo Nome");
			String nome= new Scanner(System.in).nextLine();
			log.setNomeUtente(vendor.id, nome);
		}else if(feedback==2) {
			System.out.println("Inserisci nuovo Cognome");
			String cognome= new Scanner(System.in).nextLine();
			log.setCognome(vendor.id, cognome);
		}else if(feedback==3) {
			System.out.println("Inserisci nuova Email");
			String email= new Scanner(System.in).nextLine();
			log.setEmailUtente(vendor.id, email);
		}else if(feedback==4) {
			System.out.println("Inserisci nuovo Telefono");
			String telefono= new Scanner(System.in).nextLine();
			log.setTelefono(vendor.id, telefono);
		}else if(feedback==5) {
			System.out.println("Inserisci nuovo Domicilio");
			String domicilio= new Scanner(System.in).nextLine();
			log.setDomicilio(vendor.id, domicilio);
		}else if(feedback==6) {
			System.out.println("Inserisci nuovo username");
			String username= new Scanner(System.in).nextLine();
			log.setUsername(vendor.id, username);
		}
	}
	
	//METODO DI ELIMINAZIONE UTENTE
	@Override
	public void delete() {
		log.eliminaUtente(vendor.id);
	}
	
	//METODO CREAZIONE NEGOZIO
	public void createNegozio(){
		String nameNegozio;
		Categoria categoria;
		String emailNegozio;
		String telefonoNegozio;
			
		System.out.println("inserisci nome negozio");
		nameNegozio = new Scanner(System.in).nextLine();
			
		System.out.println("inserisci 1-ESTETICA, 2-ABBIGLIAMENTO, 3-FARMACEUTICA");
		int feedback = new Scanner(System.in).nextInt();
		if(feedback==1){
			categoria=Categoria.ESTETICA;
		}else if(feedback==2){
			categoria=Categoria.ABBIGLIAMENTO;
		}else{
			categoria=Categoria.FARMACEUTICA;
		}
			
		System.out.println("inserisci email negozio");
		emailNegozio = new Scanner(System.in).nextLine();
		
		System.out.println("inserisci telefono negozio");
		telefonoNegozio = new Scanner(System.in).nextLine();
			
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
	public void modificaNegozio(){
		System.out.println("Cosa vuoi modificare?: 1-nome, 2-categoria, 3-email, 4-telefono");
		int feedback = new Scanner(System.in).nextInt();
		if(feedback==1) {
			System.out.println("Inserisci nuovo Nome");
			String nome= new Scanner(System.in).nextLine();
			log.setNomeNegozio(vendor.myNegozio.id, nome);
		}else if(feedback==2) {
			System.out.println("Inserisci 1-ESTETICA, 2.ABBIGLIAMENTO, 3-FARMACEUTICA");
			int c= new Scanner(System.in).nextInt();
			if(c==1){
				log.setCategoria(vendor.myNegozio.id, Categoria.ESTETICA);
			}else if(c==2){
				log.setCategoria(vendor.myNegozio.id, Categoria.ABBIGLIAMENTO);
			}else{
				log.setCategoria(vendor.myNegozio.id, Categoria.FARMACEUTICA);
			}
		}else if(feedback==3) {
			System.out.println("Inserisci nuova Email");
			String email= new Scanner(System.in).nextLine();
			log.setEmailNegozio(vendor.myNegozio.id, email);
		}else if(feedback==4) {
			System.out.println("Inserisci nuovo Telefono");
			String telefono= new Scanner(System.in).nextLine();
			log.setTelefonoNegozio(vendor.myNegozio.id, telefono);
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
