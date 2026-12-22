package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Utente {
	public int id;
	String nome;
	String cognome;
	String email;
	public List<String> indirizzi;
	String telefono;
	public String username;
	String pw;
	
	public Utente() {} 
	
	public Utente(String nome, String cognome, String email, String indirizzo, String telefono, int id) {
		this.nome=nome;
		this.cognome=cognome;
		this.email=email;
		this.indirizzi=new ArrayList<String>();
		this.indirizzi.add(indirizzo);
		this.telefono=telefono;
		this.id=id;
	}
	
	public void setNome(String nuovoNome) {
		this.nome=nuovoNome;
	}
	
	public void setCognome(String nuovoCognome) {
		this.cognome=nuovoCognome;
	}
	
	public void setEmail(String nuovaEmail) {
		this.email=nuovaEmail;
	}
	
	public void setTelefono(String nuovoTelefono) {
		this.email=nuovoTelefono;
	}
	
	
	public void addIndirizzo(String nuovoIndirizzo){
		this.indirizzi.add(nuovoIndirizzo);
	}
	
	public void removeIndirizzo(String oldIndirizzo) {
		int id=-1;
		for (int i = 0; i < indirizzi.size(); i++) {
            if (Objects.equals(indirizzi.get(i), oldIndirizzo)) {
                id=i;
                break;
            }
        }
		if(id!=-1) {
			this.indirizzi.remove(id);
		}
	}
}
