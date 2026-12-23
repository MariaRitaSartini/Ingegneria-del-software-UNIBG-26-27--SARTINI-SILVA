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
import model.Cliente;
import model.Ordine;

public class OrdineLogic {
	//INDIRIZZO DB
	String DB_REL_FILE = "database.db3";
	String DB_URL = "jdbc:sqlite:" + DB_REL_FILE;
	
	//CLASSI DI LOGICA
	ProdottoLogic pl;
	DettaglioLogic dl;
	
	//UNICA ISTANZA DELLA CLASSE
	private static OrdineLogic instance;
	
	//ID CREAZIONE PRODOTTI
	int id=0;
	Date data;
	
	//OGGETTI CREATI
	public List<Ordine> ordini;
	
	//COSTRUTTORE
	private OrdineLogic() {
		data=new Date();
		String query = "SELECT MAX(ID_ORDINE) FROM ORDINE";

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
		pl=ProdottoLogic.getInstance();
		dl= DettaglioLogic.getInstance();
		ordini=new ArrayList<Ordine>();
	}
	
	public static OrdineLogic getInstance() {
		if(instance==null) {
			instance=new OrdineLogic();
		}
		return instance;
	}
	
	//GETTER
	
	//GET ID ORDINE
	public int getId(int idNegozio) {
		int idOrdine=-1;
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
					
			//query
			String query= "SELECT ID_ORDINE FROM ORDINE WHERE ID_NEGOZIO ="+idNegozio;
			ResultSet res;
			Statement s=conn.createStatement();
			res=s.executeQuery(query);
			
			if (res.next()) {
			    idOrdine=res.getInt("ID_ORDINE");
			}
				 
			//chiusura connessione 
			conn.close();
				
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return idOrdine;
	}
	
	//GET DATA
	public Date getData(int id) {
		Date data=null;
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
					
			//query
			String query= "SELECT * FROM ORDINE WHERE ID_ORDINE ="+id;
			
			ResultSet res;
			Statement s=conn.createStatement();
			res=s.executeQuery(query);
				
			if (res.next()) {
				String string = res.getString("DATA");                       
				data = string == null ? null : java.sql.Date.valueOf(string);    
			}
			 
			//chiusura connessione 
			conn.close();
				
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return data;
	}
	
	//GET STATO
	public int getStato(int id) {
		int stato=-1;
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
					
			//query
			String query= "SELECT * FROM ORDINE WHERE ID_ORDINE ="+id;
			ResultSet res;
			Statement s=conn.createStatement();
			res=s.executeQuery(query);
				
			if (res.next()) {
			    stato=res.getInt("STATO");
			}
				 
			//chiusura connessione 
			conn.close();
				
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return stato;
	}
	
	//GET INDIRIZZO
	public String getAddress(int id) {
		String indirizzo=null;
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
						
			//query
			String query= "SELECT * FROM ORDINE WHERE ID_ORDINE ="+id;
			ResultSet res;
			Statement s=conn.createStatement();
			res=s.executeQuery(query);
					
			if (res.next()) {
			    indirizzo=res.getString("INDIRIZZO");
			}
				 
			//chiusura connessione 
			conn.close();
					
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return indirizzo;
	}
	
	//GET ID CLIENTE
	public int getCliente(int id) {
		int idCliente=-1;
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
					
			//query
			String query= "SELECT * FROM ORDINE WHERE ID_ORDINE ="+id;
			ResultSet res;
			Statement s=conn.createStatement();
			res=s.executeQuery(query);
					
			if (res.next()) {
			    idCliente= res.getInt("ID_CLIENTE");
			}
				 
			//chiusura connessione 
			conn.close();
					
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return idCliente;
	}
	
	//GET ID NEGOZIO
	public int getNegozio(int id) {
		int idNegozio=-1;
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
						
			//query
			String query= "SELECT * FROM ORDINE WHERE ID_ORDINE ="+id;
			ResultSet res;
			Statement s=conn.createStatement();
			res=s.executeQuery(query);
						
			if (res.next()) {
			    idNegozio= res.getInt("ID_NEGOZIO");
			}
					 
			//chiusura connessione 
			conn.close();
						
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return idNegozio;
	}
	
	//SETTER - IMPLEMENTATI SOLO QUELLI CHE HANNO SENSO
	//SET STATO
    public void setStato(int id, int nuovoStato) {
    	String query = "UPDATE ORDINE SET STATO = " + nuovoStato +
                " WHERE ID_ORDINE = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
    //SET INDIRIZZO
    public void setIndirizzo(int id, String nuovoAddress) {
    	String query = "UPDATE ORDINE SET INDIRIZZO = '" + nuovoAddress +
                "' WHERE ID_ORDINE = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
	
	//---------------------------------------------------------------------------------------------
	//-----------------------METODO DI CREAZIONE DELL'ORDINE---------------------------------------
	//---------------------------------------------------------------------------------------------
	public void creaOrdine(Cliente c, int idNegozio, String indirizzo) {
		//AGGIUNTA NEL DATABASE
		data = new java.sql.Date(System.currentTimeMillis());
			try {
					Connection conn = DriverManager.getConnection(DB_URL); 
							
					//query
					String query= "INSERT INTO ORDINE "+"(ID_ORDINE, DATA, STATO, INDIRIZZO, ID_CLIENTE, ID_NEGOZIO) " +
				            "VALUES ('" +
				            this.id + "', '" +
				            data + "', '" +
				            0 + "', '" +                 //0 -> stato di elaborazione 
				            indirizzo + "', '" +
				            c.id + "', '" +
				            idNegozio + "')";
					
					Statement st = conn.createStatement();
					st.executeUpdate(query);
					
					Ordine o =new Ordine(this.id, (java.sql.Date) data, indirizzo, c.id, idNegozio);
					
					ordini.add(o);
					
					//chiusura connessione 
					conn.close();
						
					} catch (SQLException e) {
					  System.out.println(e.getMessage());
					}
			//CREAZIONE DEI DETTAGLI
			for (Map.Entry<Integer, Integer> elemento : c.myChart.prodotti.entrySet()) {
			    int chiave = elemento.getKey();  //ID DEL PRODOTTO
			    int valore = elemento.getValue();  //QUANTITA' ACQUISTATA DEL PRODOTTO
			    double prezzo= pl.getPrezzo(chiave);
			    dl.creaDettaglio(this.id, chiave, valore, prezzo);
			}
			
			id++;
	}
	
	//---------------------------------------------------------------------------------------------
	//-------------------------METODO DI ACQUISTO DI UN CARRELLO-----------------------------------
	//---------------------------------------------------------------------------------------------
	public void buyChart(Cliente c, String indirizzo) {
		//LISTA NEGOZI FORNITORI
		List<Integer> idNegozi=new ArrayList<Integer>();
		//ITERAZIONE DEGLI ELEMENTI
		for (Map.Entry<Integer, Integer> elemento : c.myChart.prodotti.entrySet()) {
		    int chiave = elemento.getKey();      //ID DEL PRODOTTO
		    int valore = elemento.getValue();    //QUANTITA' ACQUISTATA DEL PRODOTTO
		    double prezzo= pl.getPrezzo(chiave); //PREZZO
		    int i=pl.getIdNeg(chiave);           //ID DEL NEGOZIO
		    if(idNegozi.contains(i)) {
		    	int idOrdine=getId(i);
		    	dl.creaDettaglio(idOrdine, chiave, valore, prezzo);
		    }else {
		    	idNegozi.add(i);
		    	creaOrdine(c, i, indirizzo);
		    }
		}
	}

	
	//---------------------------------------------------------------------------------------------
	//-----------------------AGGIORNAMENTO DELLO STATO DI UN ORDINE--------------------------------
	//---------------------------------------------------------------------------------------------
	public void aggiornamentoStato(int stato, int idOrdine) {
		//0-> ordine in elaborazione
		//1-> ordine in transito
		//2->ordine consegnato
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
					
			//query
			String query = "UPDATE ORDINE SET STATO = "+stato+" WHERE ID_ORDINE = "+idOrdine;

			
			Statement st = conn.createStatement();
			st.executeUpdate(query);
				 
			//chiusura connessione 
			conn.close();
			
			for(int i=0; i<ordini.size(); i++) {
				if(ordini.get(i).id==idOrdine) {
					ordini.get(i).setStato(stato);
				}
			}
				
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			}
		
	}
	
	//---------------------------------------------------------------------------------------------
	//---------------------------MODIFICA INDIRIZZO DI CONSEGNA------------------------------------
	//---------------------------------------------------------------------------------------------
	public void aggiornaIndirizzo(int idOrdine, String indirizzo) {
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
					
			//query
			String query = "UPDATE ORDINE SET INDIRIZZO = '"+indirizzo+"' WHERE ID_ORDINE = "+idOrdine;

			
			Statement st = conn.createStatement();
			st.executeUpdate(query);
				 
			//chiusura connessione 
			conn.close();
			
			for(int i=0; i<ordini.size(); i++) {
				if(ordini.get(i).id==idOrdine) {
					ordini.get(i).setAddress(indirizzo);
				}
			}
				
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			}
	}
	
}
