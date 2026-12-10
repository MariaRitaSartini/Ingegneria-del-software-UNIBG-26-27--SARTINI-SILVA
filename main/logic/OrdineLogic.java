package logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;
import java.util.Map;

import model.Carrello;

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
	
	private OrdineLogic() {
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
	}
	
	public static OrdineLogic getInstance() {
		if(instance==null) {
			instance=new OrdineLogic();
		}
		return instance;
	}
	
	//---------------------------------------------------------------------------------------------
	//-----------------------METODO DI CREAZIONE DELL'ORDINE---------------------------------------
	//---------------------------------------------------------------------------------------------
	public void creaOrdine(int idCliente, int idNegozio, Date data, String indirizzo, Carrello c) {
		//AGGIUNTA NEL DATABASE
			try {
					Connection conn = DriverManager.getConnection(DB_URL); 
							
					//query
					String query= "INSERT INTO ORDINE "+"(ID_ORDINE, DATA, STATO, INDIRIZZO, ID_CLIENTE, ID_NEGOZIO) " +
				            "VALUES ('" +
				            this.id + "', '" +
				            data + "', '" +
				            0 + "', '" +                 //0 -> stato di elaborazione 
				            indirizzo + "', '" +
				            idCliente + "', '" +
				            idNegozio + "')";
					
					Statement st = conn.createStatement();
					st.executeUpdate(query);
						 
					//chiusura connessione 
					conn.close();
						
					} catch (SQLException e) {
					  System.out.println(e.getMessage());
					}
			//CREAZIONE DEI DETTAGLI
			for (Map.Entry<Integer, Integer> elemento : c.prodotti.entrySet()) {
			    int chiave = elemento.getKey();  //ID DEL PRODOTTO
			    int valore = elemento.getValue();  //QUANTITA' ACQUISTATA DEL PRODOTTO
			    double prezzo= pl.getPrezzo(chiave);
			    dl.creaDettaglio(this.id, chiave, valore, prezzo);
			}
			
			id++;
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
				
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			}
		
	}
	
	
}
