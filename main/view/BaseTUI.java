package view;

import java.util.List;

/**
 * Parte comune alle due text UI: autenticazione (login/registrazione)
 * e gestione dell'area personale (visualizza / modifica / elimina).
 */
public abstract class BaseTUI {

	protected final ConsoleInput in;
	protected final View view;

	protected BaseTUI(View view, ConsoleInput in) {
		this.view = view;
		this.in = in;
	}

	/** Titolo mostrato nel menu iniziale (es. "AREA CLIENTI"). */
	protected abstract String title();

	/** Chiamato dopo un login riuscito: salva l'id nell'utente della view. */
	protected abstract void onLogin(int userId);

	/** Menu principale dell'utente loggato. Termina al logout (o dopo la cancellazione). */
	protected abstract void sessionMenu();

	// ------------------------------------------------------------------
	// MENU INIZIALE: login / registrazione
	// ------------------------------------------------------------------
	public void run() {
		boolean back = false;
		while (!back) {
			System.out.println("\n=== " + title() + " ===");
			System.out.println("1) Login");
			System.out.println("2) Registrazione");
			System.out.println("0) Indietro");
			int choice = in.readInt("Scelta: ", 0, 2);

			try {
				switch (choice) {
				case 1:
					doLogin();
					break;
				case 2:
					doRegister();
					break;
				default:
					back = true;
				}
			} catch (RuntimeException e) {
				System.out.println("Errore: " + e.getMessage());
			}
		}
	}

	private void doLogin() {
		System.out.println("\n--- Login ---");
		String username = in.readNonEmpty("Username: ");
		String pw = in.readNonEmpty("Password: ");

		int id = view.logIn(username, pw);
		// ASSUNZIONE: logIn restituisce l'id dell'utente (>0) se ok, un valore <=0 se fallisce.
		if (id > 0) {
			onLogin(id);
			System.out.println("Login effettuato. Benvenuto, " + username + "!");
			sessionMenu();
		} else {
			System.out.println("Credenziali non valide.");
		}
	}

	private void doRegister() {
		System.out.println("\n--- Registrazione ---");
		String name = in.readNonEmpty("Nome: ");
		String surname = in.readNonEmpty("Cognome: ");
		String email = in.readNonEmpty("Email: ");
		String address = in.readNonEmpty("Indirizzo: ");
		String phone = in.readNonEmpty("Telefono: ");
		String username = in.readNonEmpty("Username: ");
		String pw = in.readNonEmpty("Password: ");

		view.register(name, surname, email, address, phone, username, pw);
		System.out.println("Registrazione completata. Ora puoi effettuare il login.");
	}

	// ------------------------------------------------------------------
	// AREA PERSONALE
	// ------------------------------------------------------------------
	/**
	 * @return true se l'utente e' stato eliminato (la sessione va chiusa).
	 */
	protected boolean profileMenu() {
		while (true) {
			System.out.println("\n--- Area personale ---");
			System.out.println("1) Visualizza i miei dati");
			System.out.println("2) Modifica nome");
			System.out.println("3) Modifica cognome");
			System.out.println("4) Modifica email");
			System.out.println("5) Modifica telefono");
			System.out.println("6) Modifica indirizzo");
			System.out.println("7) Modifica username");
			System.out.println("8) Elimina il mio account");
			System.out.println("0) Indietro");
			int choice = in.readInt("Scelta: ", 0, 8);

			try {
				if (choice == 0) {
					return false;
				} else if (choice == 1) {
					printLabeled(new String[] { "Username", "Nome", "Cognome", "Email", "Telefono", "Indirizzo" },
							view.show());
				} else if (choice >= 2 && choice <= 7) {
					// L'opzione della view parte da 1 (nome) fino a 6 (username)
					int option = choice - 1;
					String newData = in.readNonEmpty("Nuovo valore: ");
					view.update(option, newData);
					System.out.println("Dato aggiornato.");
				} else {
					if (in.readYesNo("Sei sicuro di voler eliminare l'account? L'operazione e' irreversibile")) {
						view.delete();
						System.out.println("Account eliminato.");
						return true;
					}
				}
			} catch (RuntimeException e) {
				System.out.println("Errore: " + e.getMessage());
			}
		}
	}

	// ------------------------------------------------------------------
	// UTILITA' DI STAMPA
	// ------------------------------------------------------------------
	/** Stampa "etichetta: valore" per ogni elemento (l'ordine di labels deve coincidere con quello della lista). */
	protected static void printLabeled(String[] labels, List<String> values) {
		if (values == null || values.isEmpty()) {
			System.out.println("Nessun dato disponibile.");
			return;
		}
		for (int i = 0; i < values.size(); i++) {
			String label = i < labels.length ? labels[i] : "Campo " + (i + 1);
			System.out.println(label + ": " + values.get(i));
		}
	}

	/** Stampa una lista di risultati numerata, oppure "Nessun risultato". */
	protected static void printResults(List<String> results) {
		if (results == null || results.isEmpty()) {
			System.out.println("Nessun risultato.");
			return;
		}
		for (int i = 0; i < results.size(); i++) {
			System.out.println((i + 1) + ") " + results.get(i));
		}
	}
}