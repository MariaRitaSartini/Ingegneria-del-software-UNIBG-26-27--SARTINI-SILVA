package logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import model.Carrello;
import model.Categoria;
import model.Commerciante;
import model.Negozio;
import model.Utente;


public class NegozioLogic {
	public int id=0;
	
	//CLASSI LOGICHE SOTTOSTANTI
	public ProdottoLogic pl;
	public OrdineLogic ol;
	
	//CARRELLO
	public Carrello c;
	
	
	//INDIRIZZO DB
	String DB_REL_FILE = "database.db3";
	String DB_URL = "jdbc:sqlite:" + DB_REL_FILE;
	
	// Unica istanza della classe
    private static NegozioLogic instance;
	
	private NegozioLogic() {
		
		System.out.println("Creazione negozio");
		
		String query = "SELECT MAX(ID_NEGOZIO) FROM NEGOZI";

	    try (Connection conn = DriverManager.getConnection(DB_URL);
	         Statement st = conn.createStatement();
	         ResultSet rs = st.executeQuery(query)) {

	        if (rs.next()) {
	            this.id=rs.getInt(1)+1;
	        }else {
	        	this.id=0;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    pl= ProdottoLogic.getInstance();
	    ol= OrdineLogic.getInstance();
	    this.c= new Carrello();
	}
	
	public static NegozioLogic getInstance() {

        if (instance == null) {
            instance = new NegozioLogic();
        }

        return instance;
    }
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI CREAZIONE DEL NEGOZIO----------------------------------
	//-----------------------------------------------------------------------------------------
	public void createNegozio(int idProprietario, String nome, Categoria categoria, String email, String telefono) {
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
			
			//query
			String query= "INSERT INTO NEGOZI "+"(ID_NEGOZIO, NOME, CATEGORIA, EMAIL, TELEFONO, ID_PROPRIETARIO) " +
		            "VALUES ('" +
		            this.id + "', '" +
		            nome + "', '" +
		            categoria.toString() + "', '" +
		            email + "', '" +
		            telefono + "', '" +
		            idProprietario  + "')";
		            
			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			System.out.println("L'ID del tuo negozio è: "+ this.id);
			
			//chiusura connessione 
			conn.close();
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			}
		this.id++;
	}
	
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI ELIMINAZIONE DEL NEGOZIO-------------------------------
	//-----------------------------------------------------------------------------------------
	public void eliminaNegozio(int id) {
		pl.eliminaProdNegozio(id);
		try {
			
			String query = "DELETE FROM NEGOZI WHERE ID_NEGOZIO = " + id;

			Connection conn = DriverManager.getConnection(DB_URL); 
		
			Statement st = conn.createStatement();
			st.executeUpdate(query);
		 
			//chiusura connessione 
			conn.close();
			this.id--;
			
		}catch (SQLException e) {
		  System.out.println(e.getMessage());
		}
	}
	
	
	//-----------------------------------------------------------------------------------------
	//---------------METODO DI ELIMINAZIONE DEL NEGOZIO DI UN PROPRIETARIO ELIMINATO-----------	
	//-----------------------------------------------------------------------------------------
	public void eliminaProprietario(int id) {
		//OTTENGO TUTTI I NEGOZI DEL PROPRIETARIO ELIMINATO E LI ELIMINO CHIAMANDO IL METODO DIRETTO DI ELIMINAZIONE
		//DI CUI SOPRA.
		String query = "SELECT ID_NEGOZIO FROM NEGOZI WHERE ID_PROPRIETARIO =" +id;
		int result=0;
		List<Integer> negozi=new ArrayList<Integer>();

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			while (rs.next()) {
		        result = rs.getInt("ID_NEGOZIO");
		        negozi.add(result);
		    }
		} catch (SQLException e) {
			e.printStackTrace();
		}
		for (int idNegozio : negozi) {
	        this.eliminaNegozio(idNegozio);
	        this.id--;
	    }
	}
	
	//-----------------------------------------------------------------------------------------
	//----------------------------------CREAZIONE PRODOTTO-------------------------------------
	//-----------------------------------------------------------------------------------------
	public void creaProdotto(int id, String nome, String descrizione, double prezzo, int quantità){
		pl.creaProdotto(id, nome, descrizione, prezzo, quantità);
	}
	
	//-----------------------------------------------------------------------------------------
	//------------------METODO DI AGGUINTA DEL PRODOTTO AL CARRELLO----------------------------
	//-----------------------------------------------------------------------------------------
	public void addToChart(int idProdotto, int quantity) {
		//CHECK DISPONIBILITA'
		boolean disp=pl.isAvailable(idProdotto);
		if(disp==true) {
			disp=pl.isAvailableFor(idProdotto, quantity);
			if(disp==true) {
				c.addToChart(idProdotto, quantity);;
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
	public void rimuoviProdotto(int idProdotto, int quantity) {
		c.removeFromChart(idProdotto, quantity);
	}
	
	//-----------------------------------------------------------------------------------------
	//----------------------------METODO DI CREAZIONE DELL'ORDINE------------------------------
	//-----------------------------------------------------------------------------------------
	public void placeOrdine(int idCliente, int idNegozio, Date data, String indirizzo){
		ol.creaOrdine(idCliente, idNegozio, data, indirizzo, c);
	}
	
	
	//-----------------------------------------------------------------------------------------
	//----------------------------METODO DI RICERCA DI UN NEGOZIO------------------------------
	//-----------------------------------------------------------------------------------------
	public void ricercaNegozio(String nome) {
		try {			
			 Connection conn = DriverManager.getConnection(DB_URL);
				 
			 //query
			 String query="SELECT * FROM NEGOZI WHERE NOME = '" + nome + "'";
			 ResultSet res;
			 Statement s=conn.createStatement();
			 res=s.executeQuery(query);
				 
			 System.out.println("RISULTATO DI RICERCA:");
			 while (res.next()) {
				    for (int i = 1; i <= 2; i++) {
				        System.out.print(res.getString(i)+ " ");
				    }
				    System.out.println();
				}
				 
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
				 
				 
				 //query
				 ResultSet res;
				 Statement s=conn.createStatement();
				 res=s.executeQuery("SELECT * FROM NEGOZI");
				 System.out.println("Negozi presenti nel DB: ");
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
	
	
	
}
