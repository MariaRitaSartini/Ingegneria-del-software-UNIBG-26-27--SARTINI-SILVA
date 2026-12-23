package logic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import model.Cliente;
import model.Commerciante;
import model.Operazioni;
import model.Prodotto;

/**
 * Test di {@link UtenteLogic} su un database SQLite temporaneo.
 */
class UtenteLogicTest {

	/** Cartella temporanea del database. */
	@TempDir
	Path cartella;

	/** Oggetto sotto test. */
	private UtenteLogic ul;

	/** Prepara l'oggetto senza eseguire il costruttore e crea la tabella. */
	@BeforeEach
	void setUp() throws SQLException {
		ul = mock(UtenteLogic.class, CALLS_REAL_METHODS);
		ul.DB_URL = "jdbc:sqlite:" + cartella.resolve("test.db3");
		ul.nl = mock(NegozioLogic.class);
		ul.pl = mock(ProdottoLogic.class);
		ul.clienti = new ArrayList<>();
		ul.commercianti = new ArrayList<>();

		try (Connection conn = DriverManager.getConnection(ul.DB_URL);
				Statement st = conn.createStatement()) {
			st.executeUpdate("CREATE TABLE UTENTI (ID INTEGER PRIMARY KEY, NOME TEXT, "
					+ "COGNOME TEXT, EMAIL TEXT, DOMICILIO TEXT, TELEFONO TEXT, "
					+ "USERNAME TEXT, PASSWORD TEXT)");
		}
	}

	/** Crea un cliente di prova con username "mrossi". */
	private Cliente creaCliente() {
		return ul.createCliente(null, "Mario", "Rossi", "m@example.com",
				"Via Roma 1", "333", "mrossi", "segreta");
	}

	/** Crea un commerciante di prova con username "averdi". */
	private Commerciante creaCommerciante() {
		return ul.createCommerciante("Anna", "Verdi", "a@example.com",
				"Via Po 2", "347", "averdi", "chiave", null);
	}

	/** Verifica la creazione del cliente e tutti i getter. */
	@Test
	void testCreateClienteEGetter() {
		Cliente c = creaCliente();
		int id = c.getId();

		assertEquals("Mario", ul.getNome(id));
		assertEquals("Rossi", ul.getCognome(id));
		assertEquals("m@example.com", ul.getEmail(id));
		assertEquals("333", ul.getTelefono(id));
		assertEquals("Via Roma 1", ul.getDomicilio(id));
		assertEquals("mrossi", ul.getUsername(id));
		assertEquals("segreta", ul.getPw(id));
		assertTrue(ul.clienti.contains(c));
	}

	/** Verifica la creazione del commerciante. */
	@Test
	void testCreateCommerciante() {
		Commerciante c = creaCommerciante();

		assertEquals("Anna", ul.getNome(c.getId()));
		assertEquals("averdi", c.getUsername());
		assertSame(c, ul.getProprietario(c.getId()));
		assertNull(ul.getProprietario(99));
	}

	/** Verifica che un username duplicato non crei un secondo cliente. */
	@Test
	void testUsernameDuplicato() {
		creaCliente();

		assertNull(creaCliente());
		assertEquals(1, ul.clienti.size());
		assertTrue(ul.checkUsername("mrossi"));
		assertFalse(ul.checkUsername("altro"));
	}

	/** Verifica i setter sul database e sull'oggetto. */
	@Test
	void testSetter() {
		Cliente c = creaCliente();
		int id = c.getId();

		ul.setNome(id, "Luigi");
		ul.setCognome(id, "Bianchi");
		ul.setEmail(id, "l@example.com");
		ul.setTelefono(id, "348");
		ul.setDomicilio(id, "Via Po 2");
		ul.setUsername(id, "lbianchi");
		ul.setPw(id, "nuova");

		assertEquals("Luigi", ul.getNome(id));
		assertEquals("Luigi", c.getNome());
		assertEquals("Bianchi", ul.getCognome(id));
		assertEquals("l@example.com", ul.getEmail(id));
		assertEquals("348", ul.getTelefono(id));
		assertEquals("Via Po 2", ul.getDomicilio(id));
		assertTrue(c.indirizzi.contains("Via Po 2"));
		assertEquals("lbianchi", ul.getUsername(id));
		assertEquals("nuova", ul.getPw(id));
	}

	/** Verifica che un id inesistente non blocchi il programma. */
	@Test
	void testIdInesistente() {
		assertTimeoutPreemptively(Duration.ofSeconds(2), () -> ul.setNome(99, "X"));
		assertTimeoutPreemptively(Duration.ofSeconds(2), () -> ul.eliminaUtente(99));
	}

	/** Verifica che un apostrofo nel nome venga salvato correttamente. */
	@Test
	void testNomeConApostrofo() {
		Cliente c = creaCliente();
		ul.setCognome(c.getId(), "D'Angelo");

		assertEquals("D'Angelo", ul.getCognome(c.getId()));
	}

	/** Verifica il login di clienti e commercianti. */
	@Test
	void testLogin() {
		Cliente c = creaCliente();
		Commerciante com = creaCommerciante();

		assertSame(c, ul.loginCliente("mrossi", "segreta"));
		assertSame(com, ul.loginCommerciante("averdi", "chiave"));
		assertNull(ul.loginCliente("mrossi", "errata"));
		assertNull(ul.loginCommerciante("averdi", "errata"));
		assertNull(ul.loginCliente("nessuno", "x"));
		assertNull(ul.loginCommerciante("nessuno", "x"));
	}

	/** Verifica l'eliminazione di un utente. */
	@Test
	void testEliminaUtente() {
		int id = creaCliente().getId();

		ul.eliminaUtente(id);

		assertNull(ul.getNome(id));
		assertTrue(ul.clienti.isEmpty());
		verify(ul.nl).eliminaProprietario(id);
	}

	/** Verifica l'aggiunta al carrello di un prodotto disponibile. */
	@Test
	void testAddToChart() {
		Cliente c = new Cliente();
		when(ul.pl.isAvailable(5)).thenReturn(true);
		when(ul.pl.isAvailableFor(5, 2)).thenReturn(true);

		ul.addToChart(5, 2, c);

		assertEquals(2, c.myChart.prodotti.get(5));
		verify(ul.pl).aggiornaProdotto(5, 2, Operazioni.ACQUISTO);
	}

	/** Verifica che senza disponibilità il carrello resti vuoto. */
	@Test
	void testAddToChartNonDisponibile() {
		Cliente c = new Cliente();

		ul.addToChart(5, 2, c); // prodotto terminato
		when(ul.pl.isAvailable(5)).thenReturn(true);
		ul.addToChart(5, 2, c); // quantità insufficiente

		assertTrue(c.myChart.prodotti.isEmpty());
	}

	/** Verifica la rimozione dal carrello. */
	@Test
	void testRimuoviProdotto() {
		Cliente c = new Cliente();
		c.myChart.addToChart(5, 3);

		ul.rimuoviProdotto(5, 1, c);

		assertEquals(2, c.myChart.prodotti.get(5));
		verify(ul.pl).aggiornaProdotto(5, 1, Operazioni.RESTOCK);
	}

	/** Verifica l'aggiunta e la rimozione dei preferiti. */
	@Test
	void testPreferiti() {
		Cliente c = creaCliente();
		c.preferiti = new ArrayList<>();
		Prodotto p = new Prodotto(5, "Libro", "Romanzo", 20.0, true, 10, 1);

		ul.addFavourite(c, p);
		assertTrue(c.preferiti.contains(p));

		ul.removeFavourite(c, p);
		assertFalse(c.preferiti.contains(p));
	}

	/** Verifica che i metodi di stampa usino le altre logiche. */
	@Test
	void testStampe() {
		Cliente c = new Cliente();
		c.myChart.addToChart(5, 1);

		ul.printCarrello(c);
		ul.printNegozi();

		verify(ul.pl).getNome(5);
		verify(ul.nl).print();
		assertDoesNotThrow(() -> ul.print());
	}
}
