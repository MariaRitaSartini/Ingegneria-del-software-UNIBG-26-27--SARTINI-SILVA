package view;

import model.Categoria;
import model.Commerciante;

/** Text UI per i commercianti: usa VendorView. */
public class VendorTUI extends BaseTUI {

	private final VendorView vendorView;

	public VendorTUI(VendorView vendorView, ConsoleInput in) {
		super(vendorView, in);
		this.vendorView = vendorView;
	}

	@Override
	protected String title() {
		return "AREA COMMERCIANTI";
	}

	@Override
	protected boolean login(String username, String pw) {
		return vendorView.loginCommerciante(username, pw) != null;
	}

	@Override
	protected void sessionMenu() {
		boolean logout = false;
		while (!logout) {
			System.out.println("\n=== MENU COMMERCIANTE ===");
			System.out.println("1) Area personale");
			System.out.println("2) Crea negozio");
			System.out.println("3) Mostra il mio negozio");
			System.out.println("4) Modifica negozio");
			System.out.println("5) Elimina negozio");
			System.out.println("6) Aggiungi prodotto");
			System.out.println("7) Modifica prodotto");
			System.out.println("8) Elimina prodotto");
			System.out.println("9) Aggiorna stato di un ordine");
			System.out.println("0) Logout");
			int choice = in.readInt("Scelta: ", 0, 9);

			try {
				switch (choice) {
				case 1:
					logout = profileMenu(); // true se l'account e' stato eliminato
					break;
				case 2:
					creaNegozio();
					break;
				case 3:
					printLabeled(new String[] { "Nome", "Categoria", "Email", "Telefono" }, vendorView.showNegozio());
					break;
				case 4:
					modificaNegozio();
					break;
				case 5:
					if (in.readYesNo("Sei sicuro di voler eliminare il negozio?")) {
						vendorView.eliminaNegozio();
						System.out.println("Negozio eliminato.");
					}
					break;
				case 6:
					creaProdotto();
					break;
				case 7:
					modificaProdotto();
					break;
				case 8:
					eliminaProdotto();
					break;
				case 9:
				    aggiornaStatoOrdine();
				    break;
				default:
					logout = true;
				}
			} catch (RuntimeException e) {
				System.out.println("Errore: " + e.getMessage());
			}
		}
		System.out.println("Logout effettuato.");
	}

	private void creaNegozio() {
		System.out.println("\n--- Crea negozio ---");
		String nome = in.readNonEmpty("Nome negozio: ");
		Categoria categoria = chooseCategoria();
		String email = in.readNonEmpty("Email negozio: ");
		String telefono = in.readNonEmpty("Telefono negozio: ");
		vendorView.createNegozio(nome, categoria, email, telefono);
		System.out.println("Negozio creato.");
	}

	private void modificaNegozio() {
		System.out.println("\n--- Modifica negozio ---");
		System.out.println("1) Nome");
		System.out.println("2) Categoria");
		System.out.println("3) Email");
		System.out.println("4) Telefono");
		System.out.println("0) Indietro");
		int option = in.readInt("Scelta: ", 0, 4);
		if (option == 0) {
			return;
		}
		Object newData;
		if (option == 2) {
			newData = chooseCategoria();
		} else {
			newData = in.readNonEmpty("Nuovo valore: ");
		}
		vendorView.modificaNegozio(option, newData);
		System.out.println("Negozio aggiornato.");
	}

	/** Il prodotto appartiene al negozio del commerciante: serve che ne abbia uno. */
	private int idMioNegozio() {
		if (vendorView.vendor.myNegozio == null) {
			throw new IllegalStateException("Non hai ancora un negozio");
		}
		return vendorView.vendor.myNegozio.id;
	}

	private void creaProdotto() {
		System.out.println("\n--- Aggiungi prodotto ---");
		int idNegozio = idMioNegozio();
		String nome = in.readNonEmpty("Nome prodotto: ");
		String descrizione = in.readNonEmpty("Descrizione: ");
		double prezzo = in.readPositiveDouble("Prezzo: ");
		int quantita = in.readNonNegativeInt("Quantita' disponibile: ");
		vendorView.creaProdotto(idNegozio, nome, descrizione, prezzo, quantita);
		System.out.println("Prodotto creato.");
	}

	private void modificaProdotto() {
		System.out.println("\n--- Modifica prodotto ---");
		idMioNegozio(); // controlla solo che esista un negozio
		int idProdotto = in.readInt("ID del prodotto da modificare: ");

		System.out.println("1) Nome");
		System.out.println("2) Descrizione");
		System.out.println("3) Prezzo");
		System.out.println("4) Quantita'");
		System.out.println("0) Indietro");
		int option = in.readInt("Scelta: ", 0, 4);

		// IMPORTANTE: la view fa il cast (double) / (int) su newData,
		// quindi qui passo un Double per il prezzo e un Integer per la quantita'.
		Object newData;
		switch (option) {
		case 0:
			return;
		case 3:
			newData = Double.valueOf(in.readPositiveDouble("Nuovo prezzo: "));
			break;
		case 4:
			newData = Integer.valueOf(in.readNonNegativeInt("Nuova quantita': "));
			break;
		default:
			newData = in.readNonEmpty("Nuovo valore: ");
		}
		vendorView.updateProdotto(option, idProdotto, newData);
		System.out.println("Prodotto aggiornato.");
	}

	private void eliminaProdotto() {
		System.out.println("\n--- Elimina prodotto ---");
		idMioNegozio();
		int idProdotto = in.readInt("ID del prodotto da eliminare: ");
		if (in.readYesNo("Sei sicuro di voler eliminare il prodotto " + idProdotto + "?")) {
			vendorView.deleteProdotto(idProdotto);
			System.out.println("Prodotto eliminato.");
		}
	}

	/** Mostra le categorie disponibili e fa scegliere. ASSUNZIONE: Categoria e' un enum. */
	private Categoria chooseCategoria() {
		Categoria[] cats = Categoria.values();
		System.out.println("Categorie disponibili:");
		for (int i = 0; i < cats.length; i++) {
			System.out.println((i + 1) + ") " + cats[i]);
		}
		int idx = in.readInt("Categoria: ", 1, cats.length);
		return cats[idx - 1];
	}

	@Override
	protected void onLogin(int userId) {
		// TODO Auto-generated method stub
		
	}
	
	private void aggiornaStatoOrdine() {
	    System.out.println("\n--- Aggiorna stato ordine ---");
	    int idOrdine = in.readInt("ID ordine: ");
	    System.out.println("0) In elaborazione");
	    System.out.println("1) Accettato");
	    System.out.println("2) Spedito");
	    System.out.println("3) Consegnato");
	    int stato = in.readInt("Nuovo stato: ", 0, 3);
	    vendorView.aggiornaStatoOrdine(idOrdine, stato);
	    System.out.println("Stato dell'ordine aggiornato.");
	}
}