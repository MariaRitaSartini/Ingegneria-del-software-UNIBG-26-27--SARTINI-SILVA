package view;

//TODO
	import java.util.Scanner;

	import logic.Logic;
	import model.Cliente;

public class TextUI {
	

	
		
	//LOGICA 
		Logic log;
		
		//ISTANZA DEL CLIENTE LOGGATO
		public Cliente client;
		
		
		//METODO DI REGISTRAZIONE AL SISTEMA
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
			
			log.createCliente(name, surname, email, address, telefono, username, pw);
			
		}
		
		//METODO DI LOG IN AL SISTEMA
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
				this.client.id=answer;
				System.out.println("Il tuo id è: "+answer);
			}
			
		}
		
		//METODO DI APERTURA AREA PERSONALE
		public void show() {
			log.getUsername(client.id);
			log.getNomeUtente(client.id);
			log.getCognome(client.id);
			log.getEmailUtente(client.id);
			log.getTelefonoUtente(client.id);
			log.getDomicilio(client.id);
		}

		//METODO MODIFICA AREA PERSONALE
		public void update() {
			System.out.println("Cosa vuoi modificare?: 1-nome, 2-cognome, 3-email, 4-telefono, 5-domicilio, 6-username");
			int feedback = new Scanner(System.in).nextInt();
			if(feedback==1) {
				System.out.println("Inserisci nuovo Nome");
				String nome= new Scanner(System.in).nextLine();
				log.setNomeUtente(client.id, nome);
			}else if(feedback==2) {
				System.out.println("Inserisci nuovo Cognome");
				String cognome= new Scanner(System.in).nextLine();
				log.setCognome(client.id, cognome);
			}else if(feedback==3) {
				System.out.println("Inserisci nuova Email");
				String email= new Scanner(System.in).nextLine();
				log.setEmailUtente(client.id, email);
			}else if(feedback==4) {
				System.out.println("Inserisci nuovo Telefono");
				String telefono= new Scanner(System.in).nextLine();
				log.setTelefono(client.id, telefono);
			}else if(feedback==5) {
				System.out.println("Inserisci nuovo Domicilio");
				String domicilio= new Scanner(System.in).nextLine();
				log.setDomicilio(client.id, domicilio);
			}else if(feedback==6) {
				System.out.println("Inserisci nuovo username");
				String username= new Scanner(System.in).nextLine();
				log.setUsername(client.id, username);
			}
		}
		
		//METODO DI ELIMINAZIONE UTENTE
		public void delete() {
			log.eliminaUtente(client.id);
		}
		
		//METODO DI RICERCA PRODOTTO
		public void ricercaProdotto() {
			System.out.println("inserisci nome prodotto");
			String nameProdotto = new Scanner(System.in).nextLine();
			
			log.ricercaProdotto(nameProdotto);
			
		}
		
		//METODO DI RICERCA NEGOZIO
		public void ricercaNegozio() {
			System.out.println("inserisci nome negozio");
			String nameNegozio = new Scanner(System.in).nextLine();
			
			log.ricercaNegozio(nameNegozio);
		}
		
		
		
		//METODO DI AGGIUNTA PRODOTTO al CARRELLO
		public void aggiungiProdotto() {
			System.out.println("Conosci l'ID del prodotto da aggiungere al carrello?");
			String answer = new Scanner(System.in).nextLine();
			if(answer.equals("no")) {
				System.out.println("Inserisci nome prodotto: ");
				String nomeProd = new Scanner(System.in).nextLine();
				System.out.println("Prodotto trovato: ");
				log.ricercaProdotto(nomeProd);
				System.out.println("Seleziona Y per proseguire");
				String feedback = new Scanner(System.in).nextLine();
				if(feedback.equals("Y")) {
					int idProd=log.getIdProdotto(nomeProd);
					System.out.println("ID PRODOTTO = "+idProd);
					System.out.println("Inserisci quantità desiderata");
					int q= new Scanner(System.in).nextInt();
					log.addToChart(idProd, q, this.client);
					System.out.println("Prodotto aggiunto.");
				}else {
					System.out.println("Non ho trovato altri prodott, procedi con una nuova ricerca.");
				}
			}else if (answer.equals("yes")){
				int idProd;
				System.out.println("Inserisci id prodotto");
				idProd=new Scanner(System.in).nextInt();
				System.out.println("Inserisci quantità desiderata");
				int q= new Scanner(System.in).nextInt();
				log.addToChart(idProd, q, this.client);
				System.out.println("Prodotto aggiunto.");
			}
			
			
		}
		
		//TODO: IMPLEMENTARE E DEBUGGARE DA QUI IN POI
		
		//METODO di RIMOZIONE PRODOTTO DAL CARRELLO
		public void rimuoviProdotto() {
			System.out.println("Conosci l'ID del prodotto da rimuovere dal carrello?");
			String answer = new Scanner(System.in).nextLine();
			if(answer.equals("no")) {
				System.out.println("Inserisci nome prodotto: ");
				String nomeProd = new Scanner(System.in).nextLine();
				System.out.println("Prodotto trovato: ");
				log.ricercaProdotto(nomeProd);
				System.out.println("Seleziona Y per proseguire");
				String feedback = new Scanner(System.in).nextLine();
				if(feedback.equals("Y")) {
					int idProd=log.getIdProdotto(nomeProd);
					System.out.println("Inserisci quantità da rimuovere");
					int q= new Scanner(System.in).nextInt();
					log.rimuoviProdotto(idProd, q, this.client);
					System.out.println("Prodotto rimosso.");
				}else {
					System.out.println("Non ho trovato altri prodotti, procedi con una nuova ricerca.");
				}
			}else if (answer.equals("yes")){
				int idProd;
				System.out.println("Inserisci id prodotto");
				idProd=new Scanner(System.in).nextInt();
				System.out.println("Inserisci quantità desiderata");
				int q= new Scanner(System.in).nextInt();
				log.rimuoviProdotto(idProd, q, this.client);
				System.out.println("Prodotto rimosso.");
			}
		}
		
		//METODO di VISUALIZZAZIONE CARRELLO
		public void showCart() {
			System.out.println("CARRELLO: ");
			this.client.myChart.print();
		}
		
		//METODO di ACQUISTO del CARRELLO
		public void buyChart() {
			log.buyChart(client);
		}

	

}
