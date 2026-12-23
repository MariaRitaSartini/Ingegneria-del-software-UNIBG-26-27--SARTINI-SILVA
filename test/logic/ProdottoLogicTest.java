package logic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import model.Operazioni;
import model.Prodotto;

/**
 * Test di {@link ProdottoLogic} su un database SQLite temporaneo.
 */
class ProdottoLogicTest {

	/** Cartella temporanea del database. */
	@TempDir
	Path cartella;

	/** Oggetto sotto test. */
	private ProdottoLogic pl;

	/** Prepara l'oggetto senza eseguire il costruttore e crea la tabella. */
	@BeforeEach
	void setUp() throws SQLException {
		pl = mock(ProdottoLogic.class, CALLS_REAL_METHODS);
		pl.DB_URL = "jdbc:sqlite:" + cartella.resolve("test.db3");
		pl.prodotti = new ArrayList<>();

		try (Connection conn = DriverManager.getConnection(pl.DB_URL);
				Statement st = conn.createStatement()) {
			st.executeUpdate("CREATE TABLE PRODOTTO (ID INTEGER PRIMARY KEY, "
					+ "NOME TEXT, DESCRIZIONE TEXT, PREZZO REAL, "
					+ "DISPONIBILITA TEXT, QUANTITA INTEGER, ID_NEGOZIO INTEGER)");
		}
	}

	/** Crea un prodotto di prova e ne restituisce l'id. */
	private int crea(String nome, int quantita, int idNegozio) {
		int id = pl.id;
		pl.creaProdotto(idNegozio, nome, "Descrizione", 20.0, quantita);
		return id;
	}

	/** Verifica la creazione e i getter. */
	@Test
	void testCreazioneEGetter() {
		int id = crea("Libro", 10, 3);

		assertEquals(id, pl.getId("Libro"));
		assertEquals("Libro", pl.getNome(id));
		assertEquals("Descrizione", pl.getDescrizione(id));
		assertEquals(20.0, pl.getPrezzo(id));
		assertEquals(10, pl.getQuantity(id));
		assertEquals(3, pl.getIdNeg(id));
		assertEquals(id, pl.getProdotto(id).id);
		assertNull(pl.getProdotto(99));
	}

	/** Verifica tutti i setter su database e oggetto. */
	@Test
	void testSetter() {
		int id = crea("Libro", 10, 3);
		Prodotto p = pl.getProdotto(id);

		pl.setNome(id, "Penna");
		pl.setDescrizione(id, "Blu");
		pl.setPrezzo(id, 2.5);
		pl.setQuantity(id, 4);
		pl.setAvailability(id, false);

		assertEquals("Penna", pl.getNome(id));
		assertEquals("Blu", pl.getDescrizione(id));
		assertEquals(2.5, pl.getPrezzo(id));
		assertEquals(4, pl.getQuantity(id));
		assertEquals("Penna", p.getNome());
		assertEquals("Blu", p.descrizione);
		assertEquals(2.5, p.prezzo);
		assertEquals(4, p.quantity);
		assertFalse(p.availability);
	}

	/** Verifica i controlli di disponibilità. */
	@Test
	void testDisponibilita() {
		int presente = crea("Libro", 3, 1);
		int esaurito = crea("Penna", 0, 1);

		assertTrue(pl.isAvailable(presente));
		assertFalse(pl.isAvailable(esaurito));
		assertFalse(pl.isAvailable(99));
		assertTrue(pl.isAvailableFor(presente, 3));
		assertFalse(pl.isAvailableFor(presente, 4));
		assertFalse(pl.isAvailableFor(99, 1));
	}

	/** Verifica l'acquisto, anche oltre la quantità presente. */
	@Test
	void testAcquisto() {
		int id = crea("Libro", 10, 1);

		pl.aggiornaProdotto(id, 3, Operazioni.ACQUISTO);
		pl.aggiornaProdotto(id, 20, Operazioni.ACQUISTO);

		assertEquals(7, pl.getQuantity(id));
	}

	/** Verifica il rifornimento di un prodotto esaurito. */
	@Test
	void testRestock() {
		int id = crea("Libro", 0, 1);

		pl.aggiornaProdotto(id, 5, Operazioni.RESTOCK);

		assertEquals(5, pl.getQuantity(id));
	}

	/** Verifica che un acquisto aggiorni l'oggetto e notifichi. */
	@Test
	void testAcquistoNotifica() {
		int id = crea("Libro", 10, 1);
		Prodotto p = pl.getProdotto(id);
		List<String> messaggi = new ArrayList<>();
		p.addObserver(e -> messaggi.add(e.messaggio));

		pl.aggiornaProdotto(id, 3, Operazioni.ACQUISTO);

		assertEquals(7, p.quantity);
		assertEquals(List.of("QUANTITA' IN DIMINUZIONE!"), messaggi);
	}

	/** Verifica l'eliminazione di un prodotto. */
	@Test
	void testEliminaProdotto() {
		int id = crea("Libro", 1, 1);

		pl.eliminaProdotto(id);

		assertNull(pl.getNome(id));
		assertNull(pl.getProdotto(id));
	}

	/** Verifica che vengano eliminati solo i prodotti del negozio. */
	@Test
	void testEliminaProdNegozio() {
		int primo = crea("A", 1, 3);
		int secondo = crea("B", 1, 3);
		int altro = crea("C", 1, 4);

		pl.eliminaProdNegozio(3);

		assertNull(pl.getNome(primo));
		assertNull(pl.getNome(secondo));
		assertEquals("C", pl.getNome(altro));
	}

	/** Verifica che dopo un'eliminazione si possa creare un prodotto. */
	@Test
	void testIdUnivoco() {
		int primo = crea("A", 1, 1);
		crea("B", 1, 1);
		pl.eliminaProdotto(primo);

		crea("C", 1, 1);

		assertFalse(pl.ricercaProdotto("C").isEmpty());
	}

	/** Verifica la ricerca per nome e la stampa. */
	@Test
	void testRicercaEStampa() {
		int id = crea("Libro", 1, 1);

		assertEquals(List.of(String.valueOf(id), "Libro"),
				pl.ricercaProdotto("Libro"));
		assertTrue(pl.ricercaProdotto("Altro").isEmpty());
		assertDoesNotThrow(() -> pl.print());
	}
}
