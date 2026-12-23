package logic;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import model.Cliente;

/**
 * Test di {@link OrdineLogic} su un database SQLite temporaneo.
 */
class OrdineLogicTest {

	/** Cartella temporanea del database. */
	@TempDir
	Path cartella;

	/** Oggetto sotto test. */
	private OrdineLogic ol;

	/** Cliente di prova. */
	private Cliente cliente;

	/** Prepara l'oggetto senza eseguire il costruttore e crea la tabella. */
	@BeforeEach
	void setUp() throws SQLException {
		ol = mock(OrdineLogic.class, CALLS_REAL_METHODS);
		ol.DB_URL = "jdbc:sqlite:" + cartella.resolve("test.db3");
		ol.pl = mock(ProdottoLogic.class);
		ol.dl = mock(DettaglioLogic.class);
		ol.ordini = new ArrayList<>();
		cliente = new Cliente();
		cliente.id = 10;

		try (Connection conn = DriverManager.getConnection(ol.DB_URL);
				Statement st = conn.createStatement()) {
			st.executeUpdate("CREATE TABLE ORDINE (ID_ORDINE INTEGER PRIMARY KEY, "
					+ "DATA TEXT, STATO INTEGER, INDIRIZZO TEXT, "
					+ "ID_CLIENTE INTEGER, ID_NEGOZIO INTEGER)");
		}
	}

	/** Crea un ordine per il negozio indicato e ne restituisce l'id. */
	private int crea(int idNegozio) {
		int id = ol.id;
		ol.creaOrdine(cliente, idNegozio, "Via Roma 1");
		return id;
	}

	/** Verifica la creazione e i getter. */
	@Test
	void testCreazioneEGetter() {
		int id = crea(3);

		assertEquals(LocalDate.now().toString(), ol.getData(id).toString());
		assertEquals(0, ol.getStato(id));
		assertEquals("Via Roma 1", ol.getAddress(id));
		assertEquals(10, ol.getCliente(id));
		assertEquals(3, ol.getNegozio(id));
		assertEquals(1, ol.ordini.size());
	}

	/** Verifica la ricerca dell'ordine di un negozio. */
	@Test
	void testGetId() {
		crea(9);
		int id = crea(3);

		assertEquals(id, ol.getId(3));
		assertEquals(-1, ol.getId(99));
	}

	/** Verifica i due metodi che modificano lo stato. */
	@Test
	void testStato() {
		int id = crea(3);

		ol.setStato(id, 1);
		assertEquals(1, ol.getStato(id));

		ol.aggiornamentoStato(2, id);
		assertEquals(2, ol.getStato(id));
		assertEquals(2, ol.ordini.get(0).stato);
	}

	/** Verifica i due metodi che modificano l'indirizzo. */
	@Test
	void testIndirizzo() {
		int id = crea(3);

		ol.setIndirizzo(id, "Via Po 2");
		assertEquals("Via Po 2", ol.getAddress(id));

		ol.aggiornaIndirizzo(id, "Via Milano 3");
		assertEquals("Via Milano 3", ol.getAddress(id));
		assertEquals("Via Milano 3", ol.ordini.get(0).indirizzo);
	}

	/** Verifica che l'indirizzo di un ordine consegnato non cambi. */
	@Test
	void testIndirizzoOrdineConsegnato() {
		int id = crea(3);
		ol.aggiornamentoStato(3, id);

		ol.aggiornaIndirizzo(id, "Via Po 2");

		assertEquals("Via Roma 1", ol.getAddress(id));
	}

	/** Verifica un ordine per negozio e un dettaglio per prodotto. */
	@Test
	void testBuyChart() {
		cliente.myChart.addToChart(1, 2);
		cliente.myChart.addToChart(2, 1);
		cliente.myChart.addToChart(3, 4);
		when(ol.pl.getIdNeg(1)).thenReturn(100);
		when(ol.pl.getIdNeg(2)).thenReturn(100);
		when(ol.pl.getIdNeg(3)).thenReturn(200);
		when(ol.pl.getPrezzo(1)).thenReturn(5.0);
		when(ol.pl.getPrezzo(2)).thenReturn(6.0);
		when(ol.pl.getPrezzo(3)).thenReturn(7.0);

		ol.buyChart(cliente, "Via Roma 1");

		assertEquals(2, ol.ordini.size());
		verify(ol.dl).creaDettaglio(0, 1, 2, 5.0);
		verify(ol.dl).creaDettaglio(0, 2, 1, 6.0);
		verify(ol.dl).creaDettaglio(1, 3, 4, 7.0);
		verify(ol.dl, times(3)).creaDettaglio(anyInt(), anyInt(), anyInt(), anyDouble());
	}
}
