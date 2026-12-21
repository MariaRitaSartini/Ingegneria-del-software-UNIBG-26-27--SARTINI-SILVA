import java.util.Scanner;

import view.*;

import logic.NegozioLogic;
import logic.UtenteLogic;
import model.Carrello;
import model.Categoria;

public class App {
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		/*UtenteLogic u = UtenteLogic.getInstance();
		NegozioLogic nl= NegozioLogic.getInstance();
		Carrello c=new Carrello();
		int i=0, j=0, k=0, m=0;
		String name, surname, email, address, telefono, username, pw;
		while(true) {
			System.out.println("inserisci 1 per creare un nuovo profilo, 2 per eliminarne uno, "
					+ "3 per cercare un negozio, 4 per effettuare un ordine, 5 per "
					+ "aggiungere prodotti al carrello, 6 per rimuovere prodotti dal carrello, "
					+ "7 per login ad un account");
			i=new Scanner(System.in).nextInt();
			if(i==1) {
				System.out.println("inserisci 1 per creare un profilo utente, 2 per creare un profilo negozio");
				j=new Scanner(System.in).nextInt();
				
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
				if(j==1) {
					u.createCliente(name,surname,email,address,telefono,username,pw);
					
				}else if(j==2) {
					System.out.println("inserisci nome negozio");
					u.nomeNegozio = new Scanner(System.in).nextLine();
					
					System.out.println("SELEZIONA 1-ESTETICA, 2-ABBIGLIAMENTO, 3-FARMACEUTICA");
					k = new Scanner(System.in).nextInt();
					if(k==1) {
						u.cat=Categoria.ESTETICA;
					}else if(k==2) {
						u.cat=Categoria.ABBIGLIAMENTO;
					}else if(k==3) {
						u.cat=Categoria.FARMACEUTICA;
					}
					
					System.out.println("inserisci email negozio");
					u.emailNegozio = new Scanner(System.in).nextLine();
					
					System.out.println("inserisci telefono negozio");
					u.telNegozio = new Scanner(System.in).nextLine();
				
					u.createCommerciante(name,surname,email,address,telefono,username,pw);
					System.out.println("inserisci 1 per creare un nuovo prodotto, 2 per visualizzare i negozi disponibili");
					m=new Scanner(System.in).nextInt();
					if(m==1) {
						String nomeProd, descrizione;
						double prezzoProd;
						int quantity, idNegozio;
						System.out.println("inserisci id Negozio");
						idNegozio = new Scanner(System.in).nextInt();
						System.out.println("inserisci nome prodotto");
						nomeProd = new Scanner(System.in).nextLine();
						System.out.println("inserisci descrizione prodotto");
						descrizione = new Scanner(System.in).nextLine();
						System.out.println("inserisci prezzo prodotto");
						prezzoProd = new Scanner(System.in).nextDouble();
						System.out.println("inserisci quantità disponibile");
						quantity = new Scanner(System.in).nextInt();
						
						u.creaProdotto(idNegozio, nomeProd, descrizione, prezzoProd, quantity);
						u.nl.pl.print();
						
					}
					u.printNegozi();
				}
			}else if(i==2){
				System.out.println("inserisci id utente");
				int id = new Scanner(System.in).nextInt();
				u.eliminaUtente(id);
			}else if(i==3) {
				String nome;
				System.out.println("inserisci nome negozio");
				nome = new Scanner(System.in).nextLine();
				nl.ricercaNegozio(nome);
			}else if(i==4) {
				int idUtente, idNegozio;
				String indirizzo;
				System.out.println("Inserisci il tuo id ");
				idUtente = new Scanner(System.in).nextInt();
				System.out.println("Inserisci id negozio");
				idNegozio = new Scanner(System.in).nextInt();
				System.out.println("inserisci indirizzo spedizione");
				indirizzo = new Scanner(System.in).nextLine();
				nl.placeOrdine(idUtente, idNegozio, null, indirizzo);
			}else if(i==5) {
				int idProdotto, quantity;
				System.out.println("Inserisci id prodotto");
				idProdotto = new Scanner(System.in).nextInt();
				System.out.println("Inserisci quantità desiderata");
				quantity = new Scanner(System.in).nextInt();
				nl.addToChart(idProdotto, quantity);
			}else if(i==6) {
				int idProdotto, quantity;
				System.out.println("Inserisci id prodotto da rimuovere");
				idProdotto = new Scanner(System.in).nextInt();
				System.out.println("Inserisci quantità da rimuovere");
				quantity = new Scanner(System.in).nextInt();
				nl.rimuoviProdotto(idProdotto, quantity);
			}else if(i==7) {
				int idUtente;
				String nomeUtente, passw;
				System.out.println("inserisci nome utente");
				nomeUtente = new Scanner(System.in).nextLine();
				System.out.println("inserisci password");
				passw = new Scanner(System.in).nextLine();
				idUtente=u.login(nomeUtente, passw);
				System.out.println("IL TUO ID UTENTE è: "+idUtente);
			}	
			
			u.print();
		}*/
		
		while(true) {
			int result=0;
			System.out.println("inserisci 1 per interfaccia utente, 2 per interfaccia commerciante");
			result = new Scanner(System.in).nextInt();
			if(result==1) {
				BuyerView view=new BuyerView();
				
				/*while(true) {
					int feedback;
					System.out.println("Inserisci 1 per effettuare login, 2 per registrarti al servizio, "
							+ "3 per cercare un prodotto, 4 per cercare un negozio, 5 per aggiungere un prodotto al carrello, 6 per eliminare un profilo");
					feedback = new Scanner(System.in).nextInt();
					if(feedback==1) {
						System.out.println("inserisci nome utente");
						String username = new Scanner(System.in).nextLine();
						System.out.println("inserisci password");
						String pw = new Scanner(System.in).nextLine();
						int id= view.logIn(username, pw);
						view.client.id=id;
						System.out.println("ID OTTENUTO= "+id);
					}else if(feedback==2) {
						//view.register();
					}else if(feedback==3) {
						//view.ricercaProdotto();
					}else if(feedback==4) {
						//view.ricercaNegozio();
					}else if(feedback==5) {
						//view.aggiungiProdotto();
					}else if(feedback==6) {
						view.delete();
					}
				}*/
			}else if(result==2){
				VendorView view= new VendorView();
			}else {
				System.out.println("Input incorretto");
			}
		}
		
	}
	
		
}

//TODO:
//creare le view e iniziare ad usarle
//check requisiti per vedere cosa manca
//capire come inserire nuovi design pattern

//GUI E JAVADOC --> ALBE'

