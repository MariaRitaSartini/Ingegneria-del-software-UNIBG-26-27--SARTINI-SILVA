package model;

public class Negozio {
	public int id=0;
	public String nome;
	public Categoria categoria;
	public String email;
	public String telefono;
	public Commerciante myProprietario;
	
	public Negozio(String nome, Categoria categoria, String email, String telefono, Commerciante proprietario){
		this.nome=nome;
		this.categoria=categoria;
		this.email=email;
		this.telefono=telefono;
		this.myProprietario=proprietario;
	}
	
	public Negozio(Commerciante c) {
		this.nome="undefined";
		this.categoria=null;
		this.email="undefined";
		this.telefono="undefined";
		this.myProprietario=c;
		
	}
	
	public void setNegozio(String nome, Categoria categoria, String email, String telefono) {
		this.nome=nome;
		this.categoria=categoria;
		this.email=email;
		this.telefono=telefono;
	}
	
	public void setId(int id) {
		this.id=id;
	}

	public void setNome(String nome) {
	    this.nome = nome;
	}

	public void setCategoria(Categoria categoria) {
	    this.categoria = categoria;
	}

	public void setEmail(String email) {
	    this.email = email;
	}

	public void setTelefono(String telefono) {
	    this.telefono = telefono;
	}
	
	public void setMyProprietario(Commerciante myProprietario) {
	    this.myProprietario = myProprietario;
	}
}
