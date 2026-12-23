package logic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.sql.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Categoria;
import model.Cliente;
import model.Commerciante;
import model.Prodotto;

/**
 * Test di unità per la classe {@link Logic}.
 * <p>
 * Le logiche specifiche sono sostituite da mock: si verifica che
 * {@code Logic} deleghi correttamente, senza usare il database.
 * </p>
 */
class LogicTest {

	/** Oggetto sotto test. */
	private Logic logic;

	/** Prepara Logic senza eseguire il costruttore e le assegna i mock. */
	@BeforeEach
	void setUp() {
		logic = mock(Logic.class, CALLS_REAL_METHODS);
		logic.ul = mock(UtenteLogic.class);
		logic.nl = mock(NegozioLogic.class);
		logic.pl = mock(ProdottoLogic.class);
		logic.ol = mock(OrdineLogic.class);
		logic.dl = mock(DettaglioLogic.class);
	}

	/** Verifica i getter dell'utente. */
	@Test
	void testGetterUtente() {
		when(logic.ul.getNome(1)).thenReturn("Mario");
		when(logic.ul.getCognome(1)).thenReturn("Rossi");
		when(logic.ul.getEmail(1)).thenReturn("m@example.com");
		when(logic.ul.getTelefono(1)).thenReturn("333");
		when(logic.ul.getDomicilio(1)).thenReturn("Via Roma 1");
		when(logic.ul.getUsername(1)).thenReturn("mrossi");
		when(logic.ul.getPw(1)).thenReturn("segreta");

		assertEquals("Mario", logic.getNomeUtente(1));
		assertEquals("Rossi", logic.getCognome(1));
		assertEquals("m@example.com", logic.getEmailUtente(1));
		assertEquals("333", logic.getTelefonoUtente(1));
		assertEquals("Via Roma 1", logic.getDomicilio(1));
		assertEquals("mrossi", logic.getUsername(1));
		assertEquals("segreta", logic.getPw(1));
	}

	/** Verifica i setter dell'utente. */
	@Test
	void testSetterUtente() {
		logic.setNomeUtente(1, "Anna");
		logic.setCognome(1, "Verdi");
		logic.setEmailUtente(1, "a@example.com");
		logic.setTelefono(1, "347");
		logic.setDomicilio(1, "Via Po 2");
		logic.setUsername(1, "averdi");
		logic.setPw(1, "nuova");

		verify(logic.ul).setNome(1, "Anna");
		verify(logic.ul).setCognome(1, "Verdi");
		verify(logic.ul).setEmail(1, "a@example.com");
		verify(logic.ul).setTelefono(1, "347");
		verify(logic.ul).setDomicilio(1, "Via Po 2");
		verify(logic.ul).setUsername(1, "averdi");
		verify(logic.ul).setPw(1, "nuova");
	}

	/** Verifica creazione, login ed eliminazione degli utenti. */
	@Test
	void testGestioneUtenti() {
		Cliente c = new Cliente();
		Commerciante com = new Commerciante();
		when(logic.ul.createCliente(c, "n", "c", "e", "a", "t", "u", "p")).thenReturn(c);
		when(logic.ul.createCommerciante("n", "c", "e", "a", "t", "u", "p", com)).thenReturn(com);
		when(logic.ul.loginCliente("u", "p")).thenReturn(c);
		when(logic.ul.loginCommerciante("u", "p")).thenReturn(com);

		assertSame(c, logic.createCliente(c, "n", "c", "e", "a", "t", "u", "p"));
		assertSame(com, logic.createCommerciante("n", "c", "e", "a", "t", "u", "p", com));
		assertSame(c, logic.loginCliente("u", "p"));
		assertSame(com, logic.loginCommerciante("u", "p"));

		logic.eliminaUtente(1);
		verify(logic.ul).eliminaUtente(1);
	}

	/** Verifica le operazioni su carrello e preferiti. */
	@Test
	void testCarrelloEPreferiti() {
		Cliente c = new Cliente();
		Prodotto p = new Prodotto(5, "Libro", "Romanzo", 20.0, true, 10, 1);
		when(logic.pl.getProdotto(5)).thenReturn(p);

		logic.addToChart(5, 2, c);
		logic.rimuoviProdotto(5, 1, c);
		logic.printCarrello(c);
		logic.addFavourite(c, 5);
		logic.removeFavourite(c, 5);

		verify(logic.ul).addToChart(5, 2, c);
		verify(logic.ul).rimuoviProdotto(5, 1, c);
		verify(logic.ul).printCarrello(c);
		verify(logic.ul).addFavourite(c, p);
		verify(logic.ul).removeFavourite(c, p);
	}

	/** Verifica i getter e la ricerca dei negozi. */
	@Test
	void testGetterNegozio() {
		when(logic.nl.getId("Bottega")).thenReturn(3);
		when(logic.nl.getNome(3)).thenReturn("Bottega");
		when(logic.nl.getCategoria(3)).thenReturn("Libri");
		when(logic.nl.getEmail(3)).thenReturn("b@example.com");
		when(logic.nl.getTelefono(3)).thenReturn("035");
		when(logic.nl.getProprietario(3)).thenReturn("Mario");
		when(logic.nl.ricercaNegozio("Bot")).thenReturn(List.of("Bottega"));

		assertEquals(3, logic.getIdNegozio("Bottega"));
		assertEquals("Bottega", logic.getNomeNegozio(3));
		assertEquals("Libri", logic.getCategoria(3));
		assertEquals("b@example.com", logic.getEmailNegozio(3));
		assertEquals("035", logic.getTelefonoNegozio(3));
		assertEquals("Mario", logic.getProprietario(3));
		assertEquals(List.of("Bottega"), logic.ricercaNegozio("Bot"));
	}

	/** Verifica setter, creazione ed eliminazione dei negozi. */
	@Test
	void testModificaNegozio() {
		Commerciante com = new Commerciante();
		Categoria cat = Categoria.values()[0];
		when(logic.nl.createNegozio(com, "n", cat, "e", "t")).thenReturn(7);

		logic.setNomeNegozio(3, "Emporio");
		logic.setCategoria(3, cat);
		logic.setEmailNegozio(3, "e@example.com");
		logic.setTelefonoNegozio(3, "036");
		logic.setProprietario(3, 4);
		logic.createNegozio(com, "n", cat, "e", "t");
		logic.eliminaNegozio(3);

		verify(logic.nl).setNome(3, "Emporio");
		verify(logic.nl).setCategoria(3, cat);
		verify(logic.nl).setEmail(3, "e@example.com");
		verify(logic.nl).setTelefono(3, "036");
		verify(logic.nl).setProprietario(3, 4);
		verify(logic.nl).setIdNegozio(com, 7);
		verify(logic.nl).eliminaNegozio(3);
	}

	/** Verifica i getter e la ricerca dei prodotti. */
	@Test
	void testGetterProdotto() {
		when(logic.pl.getId("Libro")).thenReturn(5);
		when(logic.pl.getNome(5)).thenReturn("Libro");
		when(logic.pl.getDescrizione(5)).thenReturn("Romanzo");
		when(logic.pl.getPrezzo(5)).thenReturn(20.0);
		when(logic.pl.getQuantity(5)).thenReturn(10);
		when(logic.pl.getIdNeg(5)).thenReturn(3);
		when(logic.pl.isAvailable(5)).thenReturn(true);
		when(logic.pl.ricercaProdotto("Lib")).thenReturn(List.of("Libro"));

		assertEquals(5, logic.getIdProdotto("Libro"));
		assertEquals("Libro", logic.getNomeProdotto(5));
		assertEquals("Romanzo", logic.getDescrizione(5));
		assertEquals(20.0, logic.getPrezzo(5));
		assertEquals(10, logic.getQuantity(5));
		assertEquals(3, logic.getIdNeg(5));
		assertTrue(logic.isAvailable(5));
		assertEquals(List.of("Libro"), logic.ricercaProdotto("Lib"));
	}

	/** Verifica setter, creazione ed eliminazione dei prodotti. */
	@Test
	void testModificaProdotto() {
		logic.setNomeProdotto(5, "Penna");
		logic.setDescrizione(5, "Blu");
		logic.setPrezzo(5, 2.0);
		logic.setAvailability(5, false);
		logic.setQuantity(5, 4);
		logic.creaProdotto(3, "n", "d", 1.5, 8);
		logic.eliminaProdotto(5);

		verify(logic.pl).setNome(5, "Penna");
		verify(logic.pl).setDescrizione(5, "Blu");
		verify(logic.pl).setPrezzo(5, 2.0);
		verify(logic.pl).setAvailability(5, false);
		verify(logic.pl).setQuantity(5, 4);
		verify(logic.pl).creaProdotto(3, "n", "d", 1.5, 8);
		verify(logic.pl).eliminaProdotto(5);
	}

	/** Verifica i getter degli ordini. */
	@Test
	void testGetterOrdine() {
		Date data = Date.valueOf("2026-12-23");
		when(logic.ol.getId(3)).thenReturn(9);
		when(logic.ol.getData(9)).thenReturn(data);
		when(logic.ol.getStato(9)).thenReturn(1);
		when(logic.ol.getAddress(9)).thenReturn("Via Roma 1");
		when(logic.ol.getCliente(9)).thenReturn(2);
		when(logic.ol.getNegozio(9)).thenReturn(3);

		assertEquals(9, logic.getIdOrdine(3));
		assertEquals(data, logic.getDataOrdine(9));
		assertEquals(1, logic.getStato(9));
		assertEquals("Via Roma 1", logic.getAddress(9));
		assertEquals(2, logic.getCliente(9));
		assertEquals(3, logic.getNegozio(9));
	}

	/** Verifica creazione, acquisto e aggiornamento degli ordini. */
	@Test
	void testModificaOrdine() {
		Cliente c = new Cliente();
		c.addIndirizzo("Via Roma 1");
		c.addIndirizzo("Via Verdi 5");

		logic.setStato(9, 2);
		logic.setIndirizzo(9, "Via Po 2");
		logic.creaOrdine(c, 3);
		logic.buyChart(c, "Via Po 2");
		logic.aggiornamentoStato(3, 9);
		logic.aggiornaConsegna(9, "Via Po 3");

		verify(logic.ol).setStato(9, 2);
		verify(logic.ol).setIndirizzo(9, "Via Po 2");
		verify(logic.ol).creaOrdine(c, 3, "Via Verdi 5"); // l'ultimo indirizzo
		verify(logic.ol).buyChart(c, "Via Po 2");
		verify(logic.ol).aggiornamentoStato(3, 9);
		verify(logic.ol).aggiornaIndirizzo(9, "Via Po 3");
	}

	/** Verifica le operazioni sul dettaglio dell'ordine. */
	@Test
	void testDettaglio() {
		when(logic.dl.getIdProdotto(9)).thenReturn(5);
		when(logic.dl.getQuantity(9, 5)).thenReturn(2);
		when(logic.dl.getPrezzo(9, 5)).thenReturn(40.0);

		assertEquals(5, logic.getIdProdotto(9));
		assertEquals(2, logic.getQuantity(9, 5));
		assertEquals(40.0, logic.getPrezzo(9, 5));

		logic.creaDettaglio(9, 5, 2, 40.0);
		verify(logic.dl).creaDettaglio(9, 5, 2, 40.0);
	}
}
