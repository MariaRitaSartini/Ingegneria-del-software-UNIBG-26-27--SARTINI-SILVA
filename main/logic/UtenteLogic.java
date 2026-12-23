package logic;

import java.io.File;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import model.Categoria;
import model.Cliente;
import model.Commerciante;
//ref. Utente Service
//Si attiva quando un utente effettua una richiesta di registrazione, svolge 
//la creazione di un nuovo oggetto di tipo Utente e passa gli attributi al db
//per aggiunta di una riga.
import model.Operazioni;
import model.Prodotto;

//creazione con SINGLETON

public class UtenteLogic {
	//questi sono gli attributi che dovranno essere assegnati all'oggetto utente, la 
	//struttura potrebbe cambiare in seguito all'impelmentazione della GUI e al collegamento 
	//di essa con la logica. 
	
	//ID DI ASSEGNAZIONE
	private int id=0;
	
	//ISTANZE DELLE LOGICHE
	public NegozioLogic nl;
	public ProdottoLogic pl;
	
	// UNICA ISTANZA DELLA CLASSE
    private static UtenteLogic instance;
    
  //INDIRIZZO DB
  	String DB_REL_FILE = "database.db3";
  	String DB_URL = "jdbc:sqlite:" + DB_REL_FILE;
  	
  	//LISTE DI OGGETTI CREATI
  	public List<Cliente> clienti;
  	public List<Commerciante> commercianti;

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
	        conn.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
    	nl=NegozioLogic.getInstance();
    	pl=ProdottoLogic.getInstance();
    	this.clienti=new ArrayList<Cliente>();
    	this.commercianti=new ArrayList<Commerciante>();
    	
    }

    // Metodo per ottenere l'istanza
    public static UtenteLogic getInstance() {

        if (instance == null) {
            instance = new UtenteLogic();
        }

        return instance;
    }
	
    
    //GETTER
    
    //GET NOME
    public String getNome(int id) {
    	String query = "SELECT NOME FROM UTENTI WHERE ID =" +id;
		String result=null;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getString("NOME");
				System.out.println("IL NOME DELL'UTENTE è: "+ result);
			}
			conn.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
    }
    
  //GET COGNOME
    public String getCognome(int id) {
    	String query = "SELECT COGNOME FROM UTENTI WHERE ID =" +id;
		String result=null;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getString("COGNOME");
				System.out.println("IL COGNOME DELL'UTENTE è: "+ result);
			}
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
    }
    
  //GET EMAIL
    public String getEmail(int id) {
    	String query = "SELECT EMAIL FROM UTENTI WHERE ID =" +id;
		String result=null;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getString("EMAIL");
				System.out.println("L'EMAIL DELL'UTENTE è: "+ result);
			}
			
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
    }
    
  //GET TELEFONO
    public String getTelefono(int id) {
    	String query = "SELECT TELEFONO FROM UTENTI WHERE ID =" +id;
		String result=null;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getString("TELEFONO");
				System.out.println("IL TELEFONO DELL'UTENTE è: "+ result);
			}
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
    }
    
  //GET INDIRIZZO
    public String getDomicilio(int id) {
    	String query = "SELECT DOMICILIO FROM UTENTI WHERE ID =" +id;
		String result=null;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getString("DOMICILIO");
				System.out.println("IL DOMICILIO DELL'UTENTE è: "+ result);
			}
			
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
    }
    
  //GET USERNAME
    public String getUsername(int id) {
    	String query = "SELECT USERNAME FROM UTENTI WHERE ID =" +id;
		String result=null;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getString("USERNAME");
				System.out.println("IL USERNAME DELL'UTENTE è: "+ result);
			}
			
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
    }
    
    //GET PASSWORD
    public String getPw(int id) {
    	String query = "SELECT PASSWORD FROM UTENTI WHERE ID =" +id;
		String result=null;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getString("PASSWORD");
			}
			
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
    }
    
//SETTER
    
 //SET NOME
    public void setNome(int id, String nuovoNome) {
    	boolean updated=false;
    	
    	String query = "UPDATE UTENTI SET NOME = '" + nuovoNome +
                "' WHERE ID = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
			
			while(!updated) {
	        	for(int i=0; i<clienti.size(); i++) {
		        	if(clienti.get(i).id==id) {
		        		clienti.get(i).setNome(nuovoNome);
		        		updated=true;
		        		break;
		        	}
		        }
	        	for(int i=0; i<commercianti.size(); i++) {
	        		if(commercianti.get(i).id==id) {
	        			commercianti.get(i).setNome(nuovoNome);
	        			updated=true;
	        			break;
	        		}		
	        	}
	        }
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
  //SET COGNOME
    public void setCognome(int id, String nuovoCognome) {
    	boolean updated=false;
    	String query = "UPDATE UTENTI SET COGNOME = '" + nuovoCognome +
                "' WHERE ID = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
			
			while(!updated) {
	        	for(int i=0; i<clienti.size(); i++) {
		        	if(clienti.get(i).id==id) {
		        		clienti.get(i).setCognome(nuovoCognome);
		        		updated=true;
		        		break;
		        	}
		        }
	        	for(int i=0; i<commercianti.size(); i++) {
	        		if(commercianti.get(i).id==id) {
	        			commercianti.get(i).setCognome(nuovoCognome);
	        			updated=true;
	        			break;
	        		}		
	        	}
	        }
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
  //SET EMAIL
    public void setEmail(int id, String nuovaEmail) {
    	boolean updated=false;
    	String query = "UPDATE UTENTI SET EMAIL = '" + nuovaEmail +
                "' WHERE ID = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
			
			while(!updated) {
	        	for(int i=0; i<clienti.size(); i++) {
		        	if(clienti.get(i).id==id) {
		        		clienti.get(i).setEmail(nuovaEmail);
		        		updated=true;
		        		break;
		        	}
		        }
	        	for(int i=0; i<commercianti.size(); i++) {
	        		if(commercianti.get(i).id==id) {
	        			commercianti.get(i).setEmail(nuovaEmail);
	        			updated=true;
	        			break;
	        		}		
	        	}
	        }
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
  //SET TELEFONO
    public void setTelefono(int id, String nuovoTelefono) {
    	boolean updated=false;
    	String query = "UPDATE UTENTI SET TELEFONO = '" + nuovoTelefono +
                "' WHERE ID = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
			
			while(!updated) {
	        	for(int i=0; i<clienti.size(); i++) {
		        	if(clienti.get(i).id==id) {
		        		clienti.get(i).setTelefono(nuovoTelefono);
		        		updated=true;
		        		break;
		        	}
		        }
	        	for(int i=0; i<commercianti.size(); i++) {
	        		if(commercianti.get(i).id==id) {
	        			commercianti.get(i).setTelefono(nuovoTelefono);
	        			updated=true;
	        			break;
	        		}		
	        	}
	        }
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
  //SET INDIRIZZO
    public void setDomicilio(int id, String nuovoDomicilio) {
    	boolean updated=false;
    	
    	String query = "UPDATE UTENTI SET DOMICILIO = '" + nuovoDomicilio +
                "' WHERE ID = " + id;
    	
		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
		while(!updated) {
	       	for(int i=0; i<clienti.size(); i++) {
		       	if(clienti.get(i).id==id) {
		       		clienti.get(i).addIndirizzo(nuovoDomicilio);
		       		updated=true;
		       		break;
		       	}
		     }
	       	for(int i=0; i<commercianti.size(); i++) {
	       		if(commercianti.get(i).id==id) {
	       			commercianti.get(i).addIndirizzo(nuovoDomicilio);
	       			updated=true;
	       			break;
	         }		
	       	}
	       }
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
  //SET USERNAME
    public void setUsername(int id, String nuovoUsername) {
    	boolean updated=false;
    	
    	//CHECK ESISTENZA USERNAME
    	boolean esiste=checkUsername(nuovoUsername);
    	
    	if(esiste) {
    		System.out.println("Username già utilizzato!");
    	}else {
    		String query = "UPDATE UTENTI SET USERNAME = '" + nuovoUsername +
                    "' WHERE ID = " + id;

    		try (Connection conn = DriverManager.getConnection(DB_URL);) {

    			Statement st = conn.createStatement();
    			st.executeUpdate(query);
    			
    			conn.close();
    			
    			while(!updated) {
    	        	for(int i=0; i<clienti.size(); i++) {
    		        	if(clienti.get(i).id==id) {
    		        		clienti.get(i).setUsername(nuovoUsername);
    		        		updated=true;
    		        		break;
    		        	}
    		        }
    	        	for(int i=0; i<commercianti.size(); i++) {
    	        		if(commercianti.get(i).id==id) {
    	        			commercianti.get(i).setUsername(nuovoUsername);
    	        			updated=true;
    	        			break;
    	        		}		
    	        	}
    	        }
    			
    		} catch (SQLException e) {
    			e.printStackTrace();
    		}
    	}
    }
    
    //SET PASSWORD
    public void setPw(int id, String nuovaPw) {
    	boolean updated=false;
    	
    	String query = "UPDATE UTENTI SET PASSWORD = '" + nuovaPw +
                "' WHERE ID = " + id;
		String result=null;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
			
			while(!updated) {
	        	for(int i=0; i<clienti.size(); i++) {
		        	if(clienti.get(i).id==id) {
		        		clienti.get(i).setPw(nuovaPw);
		        		updated=true;
		        		break;
		        	}
		        }
	        	for(int i=0; i<commercianti.size(); i++) {
	        		if(commercianti.get(i).id==id) {
	        			commercianti.get(i).setPw(nuovaPw);
	        			updated=true;
	        			break;
	        		}		
	        	}
	        }
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
  //CHECK DI NON ESISTENZA DEL NOME UTENTE 
    public boolean checkUsername(String username) {
    	boolean esiste=false;
    	try {
			Connection conn = DriverManager.getConnection(DB_URL);
			
			String query= "SELECT EXISTS (SELECT 1 FROM UTENTI WHERE USERNAME = '" + username + "')";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(query);
			
			 if (rs.next()) {
			     esiste = rs.getBoolean(1);
			  }
			
			 
			//chiusura connessione 
			conn.close();
			
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			}
    	return esiste;
    }
    
	
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI CREAZIONE DEL CLIENTE----------------------------------
	//-----------------------------------------------------------------------------------------
	public Cliente createCliente(Cliente c, String name, String surname, String email, String address, String telefono, String username, String pw) {
		
		//AGGIUNTA NEL DATABASE
		try {
				boolean esiste=checkUsername(username);
				Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				
				 if (esiste) {
				    System.out.println("Username già utilizzato!");
				 } else {
				    //query
					String query= "INSERT INTO UTENTI "+"(NOME, COGNOME, EMAIL, DOMICILIO, TELEFONO, USERNAME, PASSWORD, ID) " +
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
				  
				
				 
				//chiusura connessione 
				conn.close();
				c=new Cliente();
				clienti.add(c);
				} catch (SQLException e) {
				  System.out.println(e.getMessage());
				}
		c.setCliente(name, surname, email, address, telefono, id);
		id++;
		
		return c;
	}
	
	
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI CREAZIONE DEL COMMERCIANTE-----------------------------
	//-----------------------------------------------------------------------------------------
	public Commerciante createCommerciante(String name, String surname, String email, String address, String telefono, String username, String pw, Commerciante c) {
		
		//AGGIUNTA NEL DATABASE
		try {
			boolean esiste=checkUsername(username);
			Connection conn = DriverManager.getConnection(DB_URL);
			Statement st = conn.createStatement();
			
			 if (esiste) {
			    System.out.println("Username già utilizzato!");
			 } else {
			    //query
				String query= "INSERT INTO UTENTI "+"(NOME, COGNOME, EMAIL, DOMICILIO, TELEFONO, USERNAME, PASSWORD, ID) " +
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
			 
			//chiusura connessione 
			conn.close();
			c=new Commerciante();
			commercianti.add(c);
			
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			}
		//INSERIMENTO DATI COMMERCIANTE
		c.setCommerciante(name, surname, email, address, telefono, id);
		c.setUsername(username);
		c.setPw(pw);
		
		id++;
		return c;
		
	}
	
	
	//-----------------------------------------------------------------------------------------
	//------------------------------METODO DI LOGIN PER CLIENTE--------------------------------
	//-----------------------------------------------------------------------------------------
	public Cliente loginCliente(String nomeUtente, String password) {
		try {
			Connection conn = DriverManager.getConnection(DB_URL);
			
			String query= "SELECT PASSWORD FROM UTENTI WHERE USERNAME = '" + nomeUtente + "'";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(query);
			
			if (rs.next()) {
		        String pw = rs.getString("PASSWORD");
		        if(pw.equals(password)) {
		        	for(int i=0; i<clienti.size(); i++) {
		        		if(clienti.get(i).username.equals(nomeUtente)) {
		        			//chiusura connessione 
							conn.close();
		        			return clienti.get(i);
		        		}
		        	}
					
		        }else {
		        	System.out.println("Password inesatta");
		        	
		        	//chiusura connessione 
					conn.close();
					
		        	return null;
		        }
		    } else {
		        System.out.println("Utente non trovato");
		        
		      //chiusura connessione 
				conn.close();
				
		        return null;
		    }
			
			
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			  return null;
			}
		return null;
	}
	
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI LOGIN PER COMMERCIANTE---------------------------------
	//-----------------------------------------------------------------------------------------
	public Commerciante loginCommerciante(String nomeUtente, String password) {
		try {
			Connection conn = DriverManager.getConnection(DB_URL);
			
			String query= "SELECT PASSWORD FROM UTENTI WHERE USERNAME = '" + nomeUtente + "'";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(query);
			
			if (rs.next()) {
		        String pw = rs.getString("PASSWORD");
		        if(pw.equals(password)) {
		        	for(int i=0; i<commercianti.size(); i++) {
		        		if(commercianti.get(i).username.equals(nomeUtente)) {
		        			//chiusura connessione 
							conn.close();
		        			return commercianti.get(i);
		        		}
		        	}
					
		        }else {
		        	System.out.println("Password inesatta");
		        	
		        	//chiusura connessione 
					conn.close();
					
		        	return null;
		        }
		    } else {
		        System.out.println("Utente non trovato");
		        
		      //chiusura connessione 
				conn.close();
				
		        return null;
		    }
			
			
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			  return null;
			}
		return null;
	}
	
	public Commerciante getProprietario(int id) {
		for(int i=0; i<commercianti.size(); i++) {
			if(commercianti.get(i).id==id) {
				return commercianti.get(i);
			}
		}
		return null;
	}
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI ELIMINAZIONE DELL'UTENTE-------------------------------
	//-----------------------------------------------------------------------------------------
	public void eliminaUtente(int idUtente) {
	    nl.eliminaProprietario(idUtente);
	    
	    boolean deleted=false;

	    String query = "DELETE FROM UTENTI WHERE ID = ?";

	    try (Connection conn = DriverManager.getConnection(DB_URL);
	         PreparedStatement ps = conn.prepareStatement(query)) {

	        ps.setInt(1, idUtente);
	        ps.executeUpdate();
	        
	        while(!deleted) {
	        	for(int i=0; i<clienti.size(); i++) {
		        	if(clienti.get(i).id==idUtente) {
		        		clienti.remove(i);
		        		deleted=true;
		        	}
		        }
	        	for(int i=0; i<commercianti.size(); i++) {
	        		if(commercianti.get(i).id==idUtente) {
	        			commercianti.remove(i);
	        			deleted=true;
	        		}		
	        	}
	        }
	        id--;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
		
	//-----------------------------------------------------------------------------------------
	//------------------METODO DI AGGUINTA DEL PRODOTTO AL CARRELLO----------------------------
	//-----------------------------------------------------------------------------------------
	public void addToChart(int idProdotto, int quantity, Cliente c) {
		//CHECK DISPONIBILITA'
		boolean disp=pl.isAvailable(idProdotto);
		if(disp) {
			System.out.println("check prima di aggiungere al carrello");
			disp=pl.isAvailableFor(idProdotto, quantity);
			if(disp) {
				c.myChart.addToChart(idProdotto, quantity);
				pl.aggiornaProdotto(idProdotto, quantity, Operazioni.ACQUISTO);
			}else {
				System.out.println("Ci dispiace, puoi acquistare al massimo "+pl.getQuantity(idProdotto)+" unità di prodotto");
			}
		}else {
			System.out.println("Ci dispiace, questo prodotto è terminato.");
		}
	}
		
	//-----------------------------------------------------------------------------------------
	//--------------------METODO DI RIMOZIONE DEL PRODOTTO DAL CARRELLO------------------------
	//-----------------------------------------------------------------------------------------
	public void rimuoviProdotto(int idProdotto, int quantity, Cliente c) {
		c.myChart.removeFromChart(idProdotto, quantity);
		pl.aggiornaProdotto(idProdotto, quantity, Operazioni.RESTOCK);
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
	
	//-----------------------------------------------------------------------------------------
	//-------------------------------VISUALIZZAZIONE CARRELLO----------------------------------
	//-----------------------------------------------------------------------------------------
		public void printCarrello(Cliente c) {
			for (Map.Entry<Integer, Integer> elemento : c.myChart.prodotti.entrySet()) {
			    int chiave = elemento.getKey();
			    int valore = elemento.getValue();
			    
			    String nomeArticolo=pl.getNome(chiave);

			    System.out.println("ARTICOLO: " +nomeArticolo+ "               UNITA' " + valore);
			}
		}
		
	//-----------------------------------------------------------------------------------------
	//-----------------------METODO DI AGGIUNTA PRODOTTI AI PREFERITI--------------------------
	//-----------------------------------------------------------------------------------------
		public void addFavourite(Cliente c, Prodotto p) {
			c.addFavourite(p);
		}
		
	//-----------------------------------------------------------------------------------------
	//----------------------METODO DI RIMOZIONE PRODOTTI AI PREFERITI--------------------------
	//-----------------------------------------------------------------------------------------
		public void removeFavourite(Cliente c, Prodotto p) {
			c.removeFavourite(p);
		}

}
