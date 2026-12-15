package logic;

import java.io.File;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import model.Categoria;
import model.Cliente;
import model.Commerciante;
//ref. Utente Service
//Si attiva quando un utente effettua una richiesta di registrazione, svolge 
//la creazione di un nuovo oggetto di tipo Utente e passa gli attributi al db
//per aggiunta di una riga.

//creazione con SINGLETON

public class UtenteLogic {
	//questi sono gli attributi che dovranno essere assegnati all'oggetto utente, la 
	//struttura potrebbe cambiare in seguito all'impelmentazione della GUI e al collegamento 
	//di essa con la logica. 
	private int id=0;
	//parametri del negozio
	public String nomeNegozio;
	public Categoria cat;
	public String emailNegozio;
	public String telNegozio;
			

	public NegozioLogic nl;
	
	// Unica istanza della classe
    private static UtenteLogic instance;
    
  //INDIRIZZO DB
  	String DB_REL_FILE = "database.db3";
  	String DB_URL = "jdbc:sqlite:" + DB_REL_FILE;

    // Costruttore privato
    private UtenteLogic() {
    	String query = "SELECT MAX(ID) FROM UTENTI";

	    try (Connection conn = DriverManager.getConnection(DB_URL);
	         Statement st = conn.createStatement();
	         ResultSet rs = st.executeQuery(query)) {

	        if (rs.next()) {
	            this.id=rs.getInt(1)+1;
	            System.out.println("IL MASSIMO ID UTENTE è: "+ this.id);
	        }else {
	        	this.id=0;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
    	nl=NegozioLogic.getInstance();
    }

    // Metodo per ottenere l'istanza
    public static UtenteLogic getInstance() {

        if (instance == null) {
            instance = new UtenteLogic();
        }

        return instance;
    }
	
    
    //GETTER
    
	
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI CREAZIONE DEL CLIENTE----------------------------------
	//-----------------------------------------------------------------------------------------
	public void createCliente(String name, String surname, String email, String address, String telefono, String username, String pw) {
				
		//AGGIUNTA NEL DATABASE
		try {
				Connection conn = DriverManager.getConnection(DB_URL);
				
				//CHECK DI NON ESISTENZA DEL NOME UTENTE 
				String query= "SELECT EXISTS (SELECT 1 FROM UTENTI WHERE USERNAME = '" + username + "')";
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query);
				
				 if (rs.next()) {
				     boolean esiste = rs.getBoolean(1);

				     if (esiste) {
				            System.out.println("Username già utilizzato!");
				     } else {
				    	//query
							query= "INSERT INTO UTENTI "+"(NOME, COGNOME, EMAIL, DOMICILIO, TELEFONO, USERNAME, PASSWORD, ID) " +
						            "VALUES ('" +
						            name + "', '" +
						            surname + "', '" +
						            email + "', '" +
						            address + "', '" +
						            telefono + "', '" +
						            username + "', '" +
						            pw + "', '" +
						            id + "')";
							st.executeUpdate(query);
							System.out.println("Il tuo ID è: = "+ this.id);
				     }
				  }
				
				 
				//chiusura connessione 
				conn.close();
				
				} catch (SQLException e) {
				  System.out.println(e.getMessage());
				}
		id++;
	}
	
	
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI CREAZIONE DEL COMMERCIANTE-----------------------------
	//-----------------------------------------------------------------------------------------
	public void createCommerciante(String name, String surname, String email, String address, String telefono, String username, String pw) {
		
		//AGGIUNTA NEL DATABASE
				try {
						Connection conn = DriverManager.getConnection(DB_URL);
						//CHECK DI NON ESISTENZA DEL NOME UTENTE 
						String query= "SELECT EXISTS (SELECT 1 FROM UTENTI WHERE USERNAME = '" + username + "')";
						Statement st = conn.createStatement();
						ResultSet rs = st.executeQuery(query);
						
						 if (rs.next()) {
						     boolean esiste = rs.getBoolean(1);

						     if (esiste) {
						            System.out.println("Username già utilizzato!");
						     } else {
						    	//query
									query= "INSERT INTO UTENTI "+"(NOME, COGNOME, EMAIL, DOMICILIO, TELEFONO, USERNAME, PASSWORD, ID) " +
								            "VALUES ('" +
								            name + "', '" +
								            surname + "', '" +
								            email + "', '" +
								            address + "', '" +
								            telefono + "', '" +
								            username + "', '" +
								            pw + "', '" +
								            id + "')";
									st = conn.createStatement();
									st.executeUpdate(query);
									
									System.out.println("Il tuo ID è: "+ this.id);
						     }
						  }
						
						
						//chiusura connessione 
						conn.close();
						} catch (SQLException e) {
						  System.out.println(e.getMessage());
						}
				
		nl.createNegozio(this.id, nomeNegozio, cat, emailNegozio, telNegozio);
		id++;
		
	}
	
	//-----------------------------------------------------------------------------------------
	//----------------------------------METODO DI LOGIN----------------------------------------
	//-----------------------------------------------------------------------------------------
	public int login(String nomeUtente, String password) {
		try {
			Connection conn = DriverManager.getConnection(DB_URL);
			
			String query= "SELECT PASSWORD FROM UTENTI WHERE USERNAME = '" + nomeUtente + "'";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(query);
			
			if (rs.next()) {
		        String pw = rs.getString("PASSWORD");
		        if(pw.equals(password)) {
		        	query= "SELECT ID FROM UTENTI WHERE USERNAME = '" + nomeUtente + "'";
					st = conn.createStatement();
					rs = st.executeQuery(query);
					int result=rs.getInt("ID");
					
					//chiusura connessione 
					conn.close();
					
					return result;
		        }else {
		        	System.out.println("Password inesatta");
		        	
		        	//chiusura connessione 
					conn.close();
					
		        	return -1;
		        }
		    } else {
		        System.out.println("Utente non trovato");
		        
		      //chiusura connessione 
				conn.close();
				
		        return -2;
		    }
			
			
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			  return -3;
			}
	}
	
	//METODO CREAZIONE PRODOTTO
	public void creaProdotto(int idNegozio, String nomeProd, String descrizione, double prezzo, int quantity) {
		nl.creaProdotto(idNegozio, nomeProd, descrizione, prezzo, quantity);
	}
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI ELIMINAZIONE DELL'UTENTE-------------------------------
	//-----------------------------------------------------------------------------------------
		public void eliminaUtente(int idUtente) {
			
			try {
				System.out.println("CHIAMO METODO ELIMINAZIONE NEGOZIO");
				nl.eliminaProprietario(idUtente);
				String query = "DELETE FROM UTENTI WHERE ID = " + idUtente;

				Connection conn = DriverManager.getConnection(DB_URL); 
			
				Statement st = conn.createStatement();
				st.executeUpdate(query);
				
				
				//chiusura connessione 
				conn.close();
				id--;
				
			}catch (SQLException e) {
			  System.out.println(e.getMessage());
			}
		}
	
	
	//-----------------------------------------------------------------------------------------
	//------------------------------------STAMPA DATABASE--------------------------------------
	//-----------------------------------------------------------------------------------------
	public void print() {

		try {			
			 Connection conn = DriverManager.getConnection(DB_URL);
			 System.out.println("Connessione stabilita");
			 
			 //query
			 ResultSet res;
			 Statement s=conn.createStatement();
			 res=s.executeQuery("SELECT * FROM UTENTI");
			 System.out.println("Utenti presenti nel DB: ");
			 while (res.next()) {
				    for (int i = 1; i <= 2; i++) {
				        System.out.print(res.getString(i)+ " ");
				    }
				    System.out.println();
				}
			 
			 //chiusura connessione 
			 conn.close();
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			}
	}
	
	//-----------------------------------------------------------------------------------------
	//------------------------------------STAMPA NEGOZI----------------------------------------
	//-----------------------------------------------------------------------------------------
		public void printNegozi() {
			nl.print();
		} 

}
