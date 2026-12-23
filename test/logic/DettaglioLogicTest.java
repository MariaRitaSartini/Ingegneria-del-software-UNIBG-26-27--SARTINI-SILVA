package logic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Test di {@link DettaglioLogic} su un database SQLite temporaneo.
 */
class DettaglioLogicTest {

	/** Cartella temporanea del database. */
	@TempDir
	Path cartella;

	/** Oggetto sotto test. */
	private DettaglioLogic dl;

	/** Prepara l'oggetto senza eseguire il costruttore e crea la tabella. */
	@BeforeEach
	void setUp() throws SQLException {
		dl = mock(DettaglioLogic.class, CALLS_REAL_METHODS);
		dl.DB_URL = "jdbc:sqlite:" + cartella.resolve("test.db3");

		try (Connection conn = DriverManager.getConnection(dl.DB_URL);
				Statement st = conn.createStatement()) {
			st.executeUpdate("CREATE TABLE DETTAGLIO_ORDINE (ID_ORDINE INTEGER, "
					+ "ID_PRODOTTO INTEGER, QUANTITA INTEGER, PREZZO_ACQUISTO REAL, "
					+ "PRIMARY KEY (ID_ORDINE, ID_PRODOTTO))");
		}
	}

	/** Verifica la creazione di un dettaglio e la lettura del prodotto. */
	@Test
	void testCreaDettaglioEGetIdProdotto() {
		dl.creaDettaglio(1, 5, 2, 19.99);

		assertEquals(5, dl.getIdProdotto(1));
	}

	/** Verifica la lettura della quantità di ogni prodotto. */
	@Test
	void testGetQuantity() {
		dl.creaDettaglio(1, 5, 2, 19.99);
		dl.creaDettaglio(1, 6, 7, 3.0);

		assertEquals(2, dl.getQuantity(1, 5));
		assertEquals(7, dl.getQuantity(1, 6));
	}

	/** Verifica che il prezzo mantenga i decimali. */
	@Test
	void testGetPrezzo() {
		dl.creaDettaglio(1, 5, 2, 19.99);

		assertEquals(19.99, dl.getPrezzo(1, 5), 0.001);
	}

	/** Verifica i valori restituiti quando il dettaglio non esiste. */
	@Test
	void testDettaglioInesistente() {
		assertEquals(-1, dl.getIdProdotto(99));
		assertEquals(-1, dl.getQuantity(99, 5));
		assertEquals(-1, dl.getPrezzo(99, 5));
	}
}
