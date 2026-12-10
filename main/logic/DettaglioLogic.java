package logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DettaglioLogic {
	//INDIRIZZO DB
	String DB_REL_FILE = "database.db3";
	String DB_URL = "jdbc:sqlite:" + DB_REL_FILE;
	
	int id=0;
	
	// UNICA ISTANZA DELLA CLASSE
	private static DettaglioLogic instance;

	//COSTRUTTORE
	private DettaglioLogic() {
		String query = "SELECT MAX(ID) FROM PRODOTTO";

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
	}

	//GETTER DELL'ISTANZA
	public static DettaglioLogic getInstance() {

		if (instance == null) {
			instance = new DettaglioLogic();
		}

		return instance;
	}
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI CREAZIONE DEL PRODOTTO---------------------------------
	//-----------------------------------------------------------------------------------------
	public void creaDettaglio(int idOrdine, int idProdotto, int quantity, double prezzo) {
		//AGGIUNTA NEL DATABASE
		try {
				Connection conn = DriverManager.getConnection(DB_URL); 
					
				//query
				String query= "INSERT INTO DETTAGLIO_ORDINE "+"(ID_ORDINE, ID_PRODOTTO, QUANTITA, PREZZO_ACQUISTO) " +
			            "VALUES ('" +
			            idOrdine + "', '" +
			            idProdotto + "', '" +
			            quantity + "', '" +
			            prezzo + "')";
				
				Statement st = conn.createStatement();
				st.executeUpdate(query);
					 
				//chiusura connessione 
				conn.close();
					
				} catch (SQLException e) {
				  System.out.println(e.getMessage());
				}
		id++;
	}
		

}
