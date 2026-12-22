package model;

public class Cliente extends Utente{
	
	public String username;
	String pw;
	public String indirizzo;
	public int id;
	
	//ISTANZA DEL CARRELLO
	public Carrello myChart;

	public Cliente(String nome, String cognome, String email, String indirizzo, String telefono, int id) {
		super(nome, cognome, email, indirizzo, telefono, id);
		myChart=new Carrello();
	}
	
	public Cliente() {
		myChart= new Carrello();
	}
	
	public void setCliente(String nome, String cognome, String email, String indirizzo, String telefono, int id) {
		this.nome=nome;
		this.cognome=cognome;
		this.email=email;
		this.indirizzi.add(indirizzo);
		this.telefono=telefono;
		this.id=id;
	}
	
	public void setUsername(String username){
		this.username=username;
	}
	
	public void setPw(String pw) {
		this.pw=pw;
	}
	
	public void setIndirizzo(String indirizzo) {
	    this.indirizzo = indirizzo;
	}

	public void setId(int id) {
	    this.id = id;
	}

}
