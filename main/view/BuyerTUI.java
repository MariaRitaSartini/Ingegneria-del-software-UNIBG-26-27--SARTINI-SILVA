package view;

import java.util.List;

import model.Cliente;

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
	protected boolean login(String username, String pw) {
		return buyerView.loginCliente(username, pw) != null;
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
			System.out.println("8) Modifica indirizzo di consegna di un ordine");
			System.out.println("9) Aggiungi prodotto ai preferiti");
			System.out.println("10) Rimuovi prodotto dai preferiti");
			int choice = in.readInt("Scelta: ", 0, 10);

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
				    acquistaCarrello();
				    break;
				case 8:
				    modificaIndirizzoOrdine();
					break;
				case 9: {
				    int idProdotto = in.readInt("ID prodotto da aggiungere ai preferiti: ");
				    buyerView.addFavourite(idProdotto);
				    System.out.println("Prodotto aggiunto ai preferiti.");
				    break;
				}
				case 10: {
				    int idProdotto = in.readInt("ID prodotto da rimuovere dai preferiti: ");
				    buyerView.removeFavourite(idProdotto);
				    System.out.println("Prodotto rimosso dai preferiti.");
				    break;
				}
				default:
					logout = true;
				}
			} catch (RuntimeException e) {
				System.out.println("Errore: " + e.getMessage());
			}
		}
		System.out.println("Logout effettuato.");
	}

	@Override
	protected void onLogin(int userId) {
		// TODO Auto-generated method stub
		
	}
	/** Acquisto del carrello: l'utente sceglie l'indirizzo di consegna, poi conferma. */
	private void acquistaCarrello() {
	    System.out.println("\n--- Acquisto carrello ---");
	    String indirizzo = chooseIndirizzo();
	    if (in.readYesNo("Confermi l'acquisto con consegna a: " + indirizzo + "?")) {
	        buyerView.buyChart(indirizzo);
	        System.out.println("Acquisto completato.");
	    }
	}

	/** Cambia l'indirizzo di un ordine (il controllo "non ancora consegnato" e' nella logica). */
	private void modificaIndirizzoOrdine() {
	    System.out.println("\n--- Modifica indirizzo ordine ---");
	    int idOrdine = in.readInt("ID ordine: ");
	    String indirizzo = chooseIndirizzo();
	    buyerView.modificaIndirizzoOrdine(idOrdine, indirizzo);
	    System.out.println("Indirizzo dell'ordine aggiornato.");
	}

	/** Fa scegliere tra gli indirizzi del cliente, oppure ne fa inserire uno nuovo. */
	private String chooseIndirizzo() {
	    List<String> indirizzi = buyerView.getIndirizzi();
	    if (indirizzi == null || indirizzi.isEmpty()) {
	        return in.readNonEmpty("Indirizzo di consegna: ");
	    }
	    System.out.println("Indirizzi di consegna:");
	    for (int i = 0; i < indirizzi.size(); i++) {
	        System.out.println((i + 1) + ") " + indirizzi.get(i));
	    }
	    int altro = indirizzi.size() + 1;
	    System.out.println(altro + ") Inserisci un altro indirizzo");
	    int choice = in.readInt("Scelta: ", 1, altro);
	    if (choice == altro) {
	        return in.readNonEmpty("Nuovo indirizzo: ");
	    }
	    return indirizzi.get(choice - 1);
	}
}
