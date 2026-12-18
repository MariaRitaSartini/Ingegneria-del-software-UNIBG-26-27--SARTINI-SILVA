package view;

import java.util.Scanner;

import logic.Logic;
import logic.NegozioLogic;
import logic.ProdottoLogic;
import logic.UtenteLogic;
import model.Cliente;

public class BuyerView implements View{
	
	//ISTANZE DELLE LOGICHE
		UtenteLogic ul;
		NegozioLogic nl;
		ProdottoLogic pl;
		
		public BuyerView() {
			ul=UtenteLogic.getInstance();
			nl=NegozioLogic.getInstance();
			pl=ProdottoLogic.getInstance();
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
			
			ul.createCliente(name, surname, email, address, telefono, username, pw);
			
		}
		
		//METODO DI LOG IN AL SISTEMA
		@Override
		public void logIn() {
			// TODO Auto-generated method stub
			
		}
		
		//METODO DI RICERCA PRODOTTO
		public void ricercaProdotto() {
			System.out.println("inserisci nome prodotto");
			String nameProdotto = new Scanner(System.in).nextLine();
			
			pl.ricercaProdotto(nameProdotto);
			
		}
		
		//METODO DI RICERCA NEGOZIO
		public void ricercaNegozio() {
			System.out.println("inserisci nome negozio");
			String nameNegozio = new Scanner(System.in).nextLine();
			
			nl.ricercaNegozio(nameNegozio);
		}
		
		//METODO DI ACQUISTO PRODOTTO
		public void acquistaProdotto() {
			
		}
}
