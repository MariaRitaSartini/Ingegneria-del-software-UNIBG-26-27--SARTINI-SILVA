package view;

import java.util.List;

public interface View {
	//METODO DI REGISTRAZIONE
	public void register(String name, String surname,String email, String address, String telefono, String username, String pw);
		
	//METODO DI LOGIN
	public void logIn(String username, String pw);

	//METODO DI UPDATE
	public void update(int option, String newData);

	//METODO DI SHOW
	public List<String> show();

	//METODO DI DELETE
	public void delete();
}
