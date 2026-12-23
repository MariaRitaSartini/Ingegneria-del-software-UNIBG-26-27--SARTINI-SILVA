package logic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Carrello;
import model.Operazioni;
import model.Prodotto;

//SINGLETON

public class ProdottoLogic {
	public int id=0;
	boolean disponibile=false;


	//INDIRIZZO DB
	String DB_REL_FILE = "database.db3";
	String DB_URL = "jdbc:sqlite:" + DB_REL_FILE;

	// UNICA ISTANZA DELLA CLASSE
	private static ProdottoLogic instance;
	
	//LISTA DI PRODOTTI CREATI
	List<Prodotto> prodotti;

	//COSTRUTTORE
	private ProdottoLogic() {
		String query = "SELECT MAX(ID) FROM PRODOTTO";

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				this.id=rs.getInt(1)+1;
			}else {
				this.id=0;
			}
			
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		prodotti=new ArrayList<Prodotto>();
	}

	//GETTER DELL'ISTANZA
	public static ProdottoLogic getInstance() {

		if (instance == null) {
			instance = new ProdottoLogic();
		}

		return instance;
	}
	
	
	//GETTER
	
	//GET ID
	public int getId(String nome){
		String query = "SELECT ID FROM PRODOTTO WHERE NOME = '" + nome + "'";
		int result=0;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getInt("ID");
			}

			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
	
	//GET NOME
	public String getNome(int id) {
		String query = "SELECT NOME FROM PRODOTTO WHERE ID =" +id;
		String result=null;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getString("NOME");
				System.out.println("IL NOME DEL PRODOTTO è: "+ result);
			}
			
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
	
	//GET DESCRIZIONE
	public String getDescrizione(int id) {
		String query = "SELECT DESCRIZIONE FROM PRODOTTO WHERE ID =" +id;
		String result=null;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getString("DESCRIZIONE");
				System.out.println("LA DESCRIZIONE DEL PRODOTTO è: "+ result);
			}
			
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
	
	//GET PREZZO
	public double getPrezzo(int id) {
		String query = "SELECT PREZZO FROM PRODOTTO WHERE ID =" +id;
		double result=0;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getDouble("PREZZO");
				System.out.println("IL PREZZO DEL PRODOTTO è: "+ result);
			}
			conn.close();			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
	
	//GET DISPONIBILITA-> METODO isAvailable()
	
	//GET QUANTITA
	public int getQuantity(int id) {
		String query = "SELECT QUANTITA FROM PRODOTTO WHERE ID =" +id;
		int result=0;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getInt("QUANTITA");
				System.out.println("LA QUANTITA' DEL PRODOTTO è: "+ result);
			}
			
			conn.close();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
	
	//GET ID_NEGOZIO
	public int getIdNeg(int id) {
		String query = "SELECT ID_NEGOZIO FROM PRODOTTO WHERE ID =" +id;
		int result=0;

		try (Connection conn = DriverManager.getConnection(DB_URL);
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			if (rs.next()) {
				result=rs.getInt("ID_NEGOZIO");
				System.out.println("L'ID_NEGOZIO DEL PRODOTTO è: "+ result);
			}
			
			conn.close();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
	
	//GET PRODOTTO FROM ID
	public Prodotto getProdotto(int idProdotto) {
		for(int i=0; i<prodotti.size(); i++) {
			if(prodotti.get(i).id==idProdotto) {
				return prodotti.get(i);
			}
		}
		return null;
	}
		
	
	//SETTER
	//SET NOME
    public void setNome(int id, String nuovoNome) {
    	String query = "UPDATE PRODOTTO SET NOME = '" + nuovoNome +
                "' WHERE ID = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
			
			for(int i=0; i<prodotti.size(); i++) {
				if(prodotti.get(i).id==id) {
					prodotti.get(i).setNome(nuovoNome);
				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
    //SET DESCRIZIONE
    public void setDescrizione(int id, String nuovaDescrizione) {
    	String query = "UPDATE PRODOTTO SET DESCRIZIONE = '" + nuovaDescrizione +
                "' WHERE ID = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
			
			for(int i=0; i<prodotti.size(); i++) {
				if(prodotti.get(i).id==id) {
					prodotti.get(i).setDescrizione(nuovaDescrizione);
				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
    //SET PREZZO
    public void setPrezzo(int id, double nuovoPrezzo) {
    	String query = "UPDATE PRODOTTO SET PREZZO = " + nuovoPrezzo +
                " WHERE ID = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
			
			for(int i=0; i<prodotti.size(); i++) {
				if(prodotti.get(i).id==id) {
					prodotti.get(i).setPrezzo(nuovoPrezzo);
				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
    //SET DISPONIBILITA'
    public void setAvailability(int id, boolean nuovaAvailability) {
    	String query = "UPDATE PRODOTTO SET DISPONIBILITA = " + nuovaAvailability +
                " WHERE ID = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
			
			for(int i=0; i<prodotti.size(); i++) {
				if(prodotti.get(i).id==id) {
					prodotti.get(i).setAvailability(nuovaAvailability);
				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
    
    
    //SET QUANTITA' 
    public void setQuantity(int id, int nuovaQuantity) {
    	String query = "UPDATE PRODOTTO SET QUANTITA = " + nuovaQuantity +
                " WHERE ID = " + id;

		try (Connection conn = DriverManager.getConnection(DB_URL);) {

			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			conn.close();
			
			for(int i=0; i<prodotti.size(); i++) {
				if(prodotti.get(i).id==id) {
					prodotti.get(i).setQuantity(nuovaQuantity);
				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
    }
	
    
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI CREAZIONE DEL PRODOTTO---------------------------------
	//-----------------------------------------------------------------------------------------
	public void creaProdotto(int idNegozio, String nome, String descrizione, double prezzo, int quantità) {
		if(quantità>0) {
			disponibile=true;
		}else {
			disponibile=false;
		}
		//AGGIUNTA NEL DATABASE
		try {
				Connection conn = DriverManager.getConnection(DB_URL); 
					
				//query
				String query= "INSERT INTO PRODOTTO "+"(ID, NOME, DESCRIZIONE, PREZZO, DISPONIBILITA, QUANTITA, ID_NEGOZIO) " +
			            "VALUES ('" +
			            this.id + "', '" +
			            nome + "', '" +
			            descrizione + "', '" +
			            prezzo + "', '" +
			            disponibile + "', '" +
			            quantità + "', '" +
			            idNegozio + "')";
				
				Statement st = conn.createStatement();
				st.executeUpdate(query);
					 
				Prodotto p=new Prodotto(this.id, nome, descrizione, prezzo, disponibile, quantità, idNegozio);
				
				prodotti.add(p);
				
				//chiusura connessione 
				conn.close();
				
				} catch (SQLException e) {
				  System.out.println(e.getMessage());
				}
		id++;
	}
	
	//-----------------------------------------------------------------------------------------
	//----------METODO DI AGGIORNAMENTO DATI DEL PRODOTTO POST ACQUISTO e RESTOCK--------------
	//-----------------------------------------------------------------------------------------
	public void aggiornaProdotto(int id, int unit, Operazioni op) {
		
		//CERCO IL PRODOTTO NEL DATABASE
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
			String query = null;
			
			
			if(op == Operazioni.ACQUISTO) {
				query = "UPDATE PRODOTTO " +
		                   "SET QUANTITA = QUANTITA - " + unit +
		                   " WHERE ID = " + id +
		                   " AND QUANTITA >= " + unit;
				
				
			}else if(op == Operazioni.RESTOCK) {
				query = "UPDATE PRODOTTO " +
		                   "SET QUANTITA = QUANTITA + " + unit +
		                   " WHERE ID = " + id ;
			}
			Statement st = conn.createStatement();
			int righe = st.executeUpdate(query);
			Prodotto p = getProdotto(id);
			if (righe > 0 && p != null) {
			    p.setQuantity(op, unit);
			}
				 
			//chiusura connessione 
			conn.close();
			
			} catch (SQLException e) {
			  System.out.println(e.getMessage());
			}
		
		
	}
	
	//-----------------------------------------------------------------------------------------
	//-----------------------METODO DI ELIMINAZIONE DEL PRODOTTO-------------------------------
	//-----------------------------------------------------------------------------------------
	public void eliminaProdotto(int id) {
	    String query = "DELETE FROM PRODOTTO WHERE ID = ?";

	    try (Connection conn = DriverManager.getConnection(DB_URL);
	         PreparedStatement ps = conn.prepareStatement(query)) {

	        ps.setInt(1, id);
	        ps.executeUpdate();
	        
	        for(int i=0; i<prodotti.size(); i++) {
	        	if(prodotti.get(i).id==id) {
	        		prodotti.remove(i);
	        		break;
	        	}
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	//-----------------------------------------------------------------------------------------
	//---------------METODO DI ELIMINAZIONE DEI PRODOTTI DI UN NEGOZIO ELIMINATO---------------	
	//-----------------------------------------------------------------------------------------
	public void eliminaProdNegozio(int id) {
	    String query = "SELECT ID FROM PRODOTTO WHERE ID_NEGOZIO = ?";
	    List<Integer> prodotti = new ArrayList<>();

	    try (Connection conn = DriverManager.getConnection(DB_URL);
	         PreparedStatement ps = conn.prepareStatement(query)) {

	        ps.setInt(1, id);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                prodotti.add(rs.getInt("ID"));
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    for (int idProdotto : prodotti) {
	        this.eliminaProdotto(idProdotto);
	        this.id--;
	    }
	}
	
	//-----------------------------------------------------------------------------------------
	//---------------------METODO DI CHECK DELLA DISPONIBILITA---------------------------------
	//-----------------------------------------------------------------------------------------
	public boolean isAvailable(int id){
		//CERCO IL PRODOTTO NEL DATABASE
		 boolean disponibile = false;

		    try {
		        String query = "SELECT * FROM PRODOTTO WHERE ID = " + id;

		        Connection conn = DriverManager.getConnection(DB_URL);
		        Statement st = conn.createStatement();

		        ResultSet rs = st.executeQuery(query);

		        if (rs.next()) {

		            int q = rs.getInt("QUANTITA");

		            if (q > 0) {
		                disponibile = true;
		            }


		        } 
		        rs.close();
		        st.close();
		        conn.close();

		    } catch (SQLException e) {
		        System.out.println(e.getMessage());
		    }

		    return disponibile;

	}
	
	//-----------------------------------------------------------------------------------------
	//--------------METODO DI CHECK DELLA DISPONIBILITA ALL'ACQUISTO---------------------------
	//-----------------------------------------------------------------------------------------
	public boolean isAvailableFor(int id, int quantity) {
		//CERCO IL PRODOTTO NEL DATABASE
			boolean disponibile=false;
			try {
				String query="SELECT QUANTITA FROM PRODOTTO WHERE ID = "+id;


				Connection conn = DriverManager.getConnection(DB_URL); 
				
			
				Statement st = conn.createStatement();
				ResultSet rs = st.executeQuery(query);
				
				
				if (rs.next()) {
					if(rs.getInt("QUANTITA")>=quantity) {
						disponibile=true;
					}
					
				}
			 
				//chiusura connessione 
				conn.close();
				
			}catch (SQLException e) {
			  System.out.println(e.getMessage());
			}
			
			return disponibile;
	}
	
	//-----------------------------------------------------------------------------------------
	//----------------------------METODO DI RICERCA DI UN PRODOTTO-----------------------------
	//-----------------------------------------------------------------------------------------
	public List<String> ricercaProdotto(String nome) {
		List<String> result=new ArrayList<String>();
		try {			
			 Connection conn = DriverManager.getConnection(DB_URL);
			 
				 
			 //query
			 String query="SELECT * FROM PRODOTTO WHERE NOME = '" + nome + "'";
			 ResultSet res;
			 Statement s=conn.createStatement();
			 res=s.executeQuery(query);
				 
			 System.out.println("RISULTATO DI RICERCA:");
			 while (res.next()) {
				    for (int i = 1; i <= 2; i++) {
				        result.add(res.getString(i));
				    }
				    System.out.println();
				}
				
			 conn.close();
			 
		}catch (SQLException e) {
		  System.out.println(e.getMessage());
		}
		return result;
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
				 res=s.executeQuery("SELECT * FROM PRODOTTO");
				 System.out.println("Prodotti presenti nel DB: ");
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
	
	//TODO: METODO DI ISCRIZIONE ALLA CODA PER L'ACQUISTO DI UN PRODOTTO NON DISPONIBILE
}
