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
import model.Cliente;
import model.Commerciante;
import model.Negozio;
import model.Utente;


public class NegozioLogic {
	public int id=0;
	
	//CLASSI LOGICHE SOTTOSTANTI
	public ProdottoLogic pl;
	public OrdineLogic ol;

	
	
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
	}
	
	public static NegozioLogic getInstance() {

        if (instance == null) {
            instance = new NegozioLogic();
        }

        return instance;
    }
	
	//GETTER
	//GET ID 
	public int getId(String nome) {
		int id=-2;
		try {			
			 Connection conn = DriverManager.getConnection(DB_URL);
				 
			 //query
			 String query="SELECT * FROM NEGOZI WHERE ID_NEGOZIO = "+id;
			 ResultSet res;
			 Statement s=conn.createStatement();
			 res=s.executeQuery(query);
			 
			 if(res.next()) {
				 id=res.getInt("ID_NEGOZIO");
			 }
				 
		}catch (SQLException e) {
		  System.out.println(e.getMessage());
		}
		return id;
	}
	
	//GET NOME
	public String getNome(int id) {
		String nome=null;
		try {			
			 Connection conn = DriverManager.getConnection(DB_URL);
				 
			 //query
			 String query="SELECT * FROM NEGOZI WHERE ID_NEGOZIO = "+id;
			 ResultSet res;
			 Statement s=conn.createStatement();
			 res=s.executeQuery(query);
			 
			 if(res.next()) {
				 nome=res.getString("NOME");
			 }
				 
		}catch (SQLException e) {
		  System.out.println(e.getMessage());
		}
		return nome;
	}
	
	//GET CATEGORIA
	public Categoria getCategoria(int id) {
		String categoria=null;
		try {			
			 Connection conn = DriverManager.getConnection(DB_URL);
				 
			 //query
			 String query="SELECT * FROM NEGOZI WHERE ID_NEGOZIO = "+id;
			 ResultSet res;
			 Statement s=conn.createStatement();
			 res=s.executeQuery(query);
			 
			 if(res.next()) {
				 categoria=res.getString("NOME");
			 }
				 
		}catch (SQLException e) {
		  System.out.println(e.getMessage());
		}
		if(categoria.equals(Categoria.ESTETICA.toString())) {
			return Categoria.ESTETICA;
		}else if(categoria.equals(Categoria.ABBIGLIAMENTO.toString())) {
			return Categoria.ABBIGLIAMENTO;
		}else {
			return Categoria.FARMACEUTICA;
		}
	}
	
	//GET EMAIL
	public String getEmail(int id) {
		String email=null;
		try {			
			 Connection conn = DriverManager.getConnection(DB_URL);
				 
			 //query
			 String query="SELECT * FROM NEGOZI WHERE ID_NEGOZIO = "+id;
			 ResultSet res;
			 Statement s=conn.createStatement();
			 res=s.executeQuery(query);
			 
			 if(res.next()) {
				 email=res.getString("EMAIL");
			 }
				 
		}catch (SQLException e) {
		  System.out.println(e.getMessage());
		}
		return email;
	}
	
	//GET TELEFONO
	public String getTelefono(int id) {
		String telefono=null;
		try {			
			 Connection conn = DriverManager.getConnection(DB_URL);
				 
			 //query
			 String query="SELECT * FROM NEGOZI WHERE ID_NEGOZIO = "+id;
			 ResultSet res;
			 Statement s=conn.createStatement();
			 res=s.executeQuery(query);
			 
			 if(res.next()) {
				 telefono=res.getString("TELEFONO");
			 }
				 
		}catch (SQLException e) {
		  System.out.println(e.getMessage());
		}
		return telefono;
	}
	
	//GET ID_PROPRIETARIO
	public String getProprietario(int id) {
		String idProprietario=null;
		try {			
			 Connection conn = DriverManager.getConnection(DB_URL);
				 
			 //query
			 String query="SELECT * FROM NEGOZI WHERE ID_NEGOZIO = "+id;
			 ResultSet res;
			 Statement s=conn.createStatement();
			 res=s.executeQuery(query);
			 
			 if(res.next()) {
				 idProprietario=res.getString("ID_PROPRIETARIO");
			 }
				 
		}catch (SQLException e) {
		  System.out.println(e.getMessage());
		}
		return idProprietario;
	}
	
	
	//SETTER
    
	 //SET NOME
	    public void setNome(int id, String nuovoNome) {
	    	String query = "UPDATE NEGOZI SET NOME = '" + nuovoNome +
	                "' WHERE ID = " + id;

			try (Connection conn = DriverManager.getConnection(DB_URL);) {

				Statement st = conn.createStatement();
				st.executeUpdate(query);
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
	    }
	    
	  //SET CATEGORIA
	    public void setCategoria(int id, Object categoria) {
	    	String nuovaCat=null;
	    	nuovaCat=categoria.toString();
	    	String query = "UPDATE NEGOZI SET CATEGORIA = '" + nuovaCat +
	                "' WHERE ID = " + id;

			try (Connection conn = DriverManager.getConnection(DB_URL);) {

				Statement st = conn.createStatement();
				st.executeUpdate(query);
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
	    }
	    
	  //SET EMAIL
	    public void setEmail(int id, String nuovaEmail) {
	    	String query = "UPDATE NEGOZI SET EMAIL = '" + nuovaEmail +
	                "' WHERE ID = " + id;

			try (Connection conn = DriverManager.getConnection(DB_URL);) {

				Statement st = conn.createStatement();
				st.executeUpdate(query);
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
	    }
	    
	  //SET TELEFONO
	    public void setTelefono(int id, String nuovoTelefono) {
	    	String query = "UPDATE NEGOZI SET TELEFONO = '" + nuovoTelefono +
	                "' WHERE ID = " + id;

			try (Connection conn = DriverManager.getConnection(DB_URL);) {

				Statement st = conn.createStatement();
				st.executeUpdate(query);
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
	    }
	    
	  //SET ID PROPRIETARIO
	    public void setProprietario(int id, int nuovoId) {
	    	String query = "UPDATE NEGOZI SET ID_PROPRIETARIO = " +nuovoId+
	                " WHERE ID = " + id;

			try (Connection conn = DriverManager.getConnection(DB_URL);) {

				Statement st = conn.createStatement();
				st.executeUpdate(query);
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
	    }
	    
	 
	    
	
	
	//-----------------------------------------------------------------------------------------
	//------------------------METODO DI CREAZIONE DEL NEGOZIO----------------------------------
	//-----------------------------------------------------------------------------------------
	public void createNegozio(Commerciante c, String nome, Categoria cat, String email, String telefono) {
		try {
			Connection conn = DriverManager.getConnection(DB_URL); 
			
			//query
			String query= "INSERT INTO NEGOZI "+"(ID_NEGOZIO, NOME, CATEGORIA, EMAIL, TELEFONO, ID_PROPRIETARIO) " +
		            "VALUES ('" +
		            this.id + "', '" +
		            nome + "', '" +
		            cat.toString() + "', '" +
		            email + "', '" +
		            telefono + "', '" +
		            c.id  + "')";
		            
			Statement st = conn.createStatement();
			st.executeUpdate(query);
			
			System.out.println("L'ID del tuo negozio è: "+ this.id);
			
			//chiusura connessione 
			conn.close();
			
			c.myNegozio.setNegozio(nome, cat, email, telefono);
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
		//METODO AUTONOMO-> non riportato in interfaccia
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
	//----------------------------METODO DI RICERCA DI UN NEGOZIO------------------------------
	//-----------------------------------------------------------------------------------------
	public List<String> ricercaNegozio(String nome) {
		List<String> result= new ArrayList<String>();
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
				        result.add(res.getString(i));
				    }
				    System.out.println();
				}
				 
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
