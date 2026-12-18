package view;

import model.Categoria;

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
	protected void onLogin(int userId) {
		// ASSUNZIONE: la view non salva l'id dopo il login, quindi lo imposto qui.
		// (VendorView.vendor e' package-private, accessibile perche' siamo nel package view)
		vendorView.vendor.id = userId;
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
			// Prodotti e catalogo: aggiungere qui quando i metodi della view saranno implementati
			System.out.println("0) Logout");
			int choice = in.readInt("Scelta: ", 0, 5);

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
}