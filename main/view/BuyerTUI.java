package view;

/** Text UI per i clienti: usa BuyerView. */
public class BuyerTUI extends BaseTUI {

	private final BuyerView buyerView;

	public BuyerTUI(BuyerView buyerView, ConsoleInput in) {
		super(buyerView, in);
		this.buyerView = buyerView;
	}

	@Override
	protected String title() {
		return "AREA CLIENTI";
	}

	@Override
	protected void onLogin(int userId) {
		// ASSUNZIONE: la view non salva l'id dopo il login, quindi lo imposto qui.
		buyerView.client.id = userId;
	}

	@Override
	protected void sessionMenu() {
		boolean logout = false;
		while (!logout) {
			System.out.println("\n=== MENU CLIENTE ===");
			System.out.println("1) Area personale");
			System.out.println("2) Cerca prodotto");
			System.out.println("3) Cerca negozio");
			System.out.println("4) Aggiungi prodotto al carrello");
			System.out.println("5) Rimuovi prodotto dal carrello");
			System.out.println("6) Mostra carrello");
			System.out.println("7) Acquista il carrello");
			System.out.println("0) Logout");
			int choice = in.readInt("Scelta: ", 0, 7);

			try {
				switch (choice) {
				case 1:
					logout = profileMenu(); // true se l'account e' stato eliminato
					break;
				case 2:
					printResults(buyerView.ricercaProdotto(in.readNonEmpty("Nome prodotto: ")));
					break;
				case 3:
					printResults(buyerView.ricercaNegozio(in.readNonEmpty("Nome negozio: ")));
					break;
				case 4: {
					int idProdotto = in.readInt("ID prodotto: ");
					int quantity = in.readPositiveInt("Quantita': ");
					buyerView.aggiungiProdotto(idProdotto, quantity);
					System.out.println("Operazione eseguita.");
					break;
				}
				case 5: {
					int idProdotto = in.readInt("ID prodotto: ");
					int quantity = in.readPositiveInt("Quantita' da rimuovere: ");
					buyerView.rimuoviProdotto(idProdotto, quantity);
					System.out.println("Operazione eseguita.");
					break;
				}
				case 6:
					buyerView.showCart();
					break;
				case 7:
					if (in.readYesNo("Confermi l'acquisto del carrello?")) {
						buyerView.buyChart();
						System.out.println("Acquisto completato.");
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
}
