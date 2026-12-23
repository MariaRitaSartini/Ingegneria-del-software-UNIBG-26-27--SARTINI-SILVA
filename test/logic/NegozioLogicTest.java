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

import model.Categoria;
import model.Commerciante;

/**
 * Test di {@link NegozioLogic} su un database SQLite temporaneo.
 */
class NegozioLogicTest {

	/** Cartella temporanea del database. */
	@TempDir
	Path cartella;

	/** Oggetto sotto test. */
	private NegozioLogic nl;

	/** Categoria di prova. */
	private final Categoria categoria = Categoria.values()[0];

	/** Prepara l'oggetto senza eseguire il costruttore e crea la tabella. */
	@BeforeEach
	void setUp() throws SQLException {
		nl = mock(NegozioLogic.class, CALLS_REAL_METHODS);
		nl.DB_URL = "jdbc:sqlite:" + cartella.resolve("test.db3");
		nl.pl = mock(ProdottoLogic.class);
		nl.ol = mock(OrdineLogic.class);
		nl.negozi = new ArrayList<>();

		try (Connection conn = DriverManager.getConnection(nl.DB_URL);
				Statement st = conn.createStatement()) {
			st.executeUpdate("CREATE TABLE NEGOZI (ID_NEGOZIO INTEGER PRIMARY KEY, "
					+ "NOME TEXT, CATEGORIA TEXT, EMAIL TEXT, TELEFONO TEXT, "
					+ "ID_PROPRIETARIO INTEGER)");
		}
	}

	/** Crea un negozio per il proprietario indicato e ne restituisce l'id. */
	private int crea(Commerciante c, int idProprietario, String nome) {
		c.id = idProprietario;
		int id = nl.createNegozio(c, nome, categoria, "n@example.com", "035");
		nl.setIdNegozio(c, id);
		return id;
	}

	/** Verifica la creazione e i getter. */
	@Test
	void testCreazioneEGetter() {
		Commerciante c = new Commerciante();
		int id = crea(c, 4, "Bottega");

		assertEquals("Bottega", nl.getNome(id));
		assertEquals(categoria.toString(), nl.getCategoria(id));
		assertEquals("n@example.com", nl.getEmail(id));
		assertEquals("035", nl.getTelefono(id));
		assertEquals("4", nl.getProprietario(id));
		assertEquals(id, c.myNegozio.id);
		assertEquals("Bottega", c.myNegozio.nome);
		assertTrue(nl.negozi.contains(c.myNegozio));
	}

	/** Verifica la ricerca dell'id a partire dal nome. */
	@Test
	void testGetId() {
		int id = crea(new Commerciante(), 4, "Bottega");

		assertEquals(id, nl.getId("Bottega"));
		assertEquals(-2, nl.getId("Inesistente"));
	}

	/** Verifica tutti i setter. */
	@Test
	void testSetter() {
		Commerciante c = new Commerciante();
		int id = crea(c, 4, "Bottega");
		Categoria nuova = Categoria.values()[Categoria.values().length - 1];

		nl.setNome(id, "Emporio");
		nl.setCategoria(id, nuova);
		nl.setEmail(id, "e@example.com");
		nl.setTelefono(id, "036");
		nl.setProprietario(id, 5);

		assertEquals("Emporio", nl.getNome(id));
		assertEquals(nuova.toString(), nl.getCategoria(id));
		assertEquals("e@example.com", nl.getEmail(id));
		assertEquals("036", nl.getTelefono(id));
		assertEquals("5", nl.getProprietario(id));
		assertEquals("Emporio", c.myNegozio.nome);
	}

	/** Verifica l'eliminazione di un negozio e dei suoi prodotti. */
	@Test
	void testEliminaNegozio() {
		int id = crea(new Commerciante(), 4, "Bottega");

		nl.eliminaNegozio(id);

		assertNull(nl.getNome(id));
		assertTrue(nl.negozi.isEmpty());
		verify(nl.pl).eliminaProdNegozio(id);
	}

	/** Verifica che vengano eliminati solo i negozi del proprietario. */
	@Test
	void testEliminaProprietario() {
		int primo = crea(new Commerciante(), 4, "A");
		int secondo = crea(new Commerciante(), 4, "B");
		int altro = crea(new Commerciante(), 5, "C");

		nl.eliminaProprietario(4);

		assertNull(nl.getNome(primo));
		assertNull(nl.getNome(secondo));
		assertEquals("C", nl.getNome(altro));
	}

	/** Verifica che dopo un'eliminazione l'id non venga duplicato. */
	@Test
	void testIdUnivoco() {
		int primo = crea(new Commerciante(), 4, "A");
		int secondo = crea(new Commerciante(), 5, "B");
		nl.eliminaNegozio(primo);

		int terzo = crea(new Commerciante(), 6, "C");

		assertNotEquals(secondo, terzo);
		assertEquals("C", nl.getNome(terzo));
	}

	/** Verifica la ricerca per nome e la stampa. */
	@Test
	void testRicercaEStampa() {
		int id = crea(new Commerciante(), 4, "Bottega");

		assertEquals(List.of(String.valueOf(id), "Bottega"),
				nl.ricercaNegozio("Bottega"));
		assertTrue(nl.ricercaNegozio("Altro").isEmpty());
		assertDoesNotThrow(() -> nl.print());
	}
}
