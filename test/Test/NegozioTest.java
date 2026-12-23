package Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Categoria;
import model.Commerciante;
import model.Negozio;

/**
 * Test di unità per la classe {@link Negozio}.
 */
class NegozioTest {

	/** Proprietario del negozio usato nei test. */
	private Commerciante proprietario;

	/** Negozio su cui vengono eseguiti i test. */
	private Negozio negozio;

	/** Categoria usata nei test. */
	private final Categoria categoria = Categoria.values()[0];

	/** Crea un proprietario e un negozio prima di ogni test. */
	@BeforeEach
	void setUp() {
		proprietario = new Commerciante();
		negozio = new Negozio("Bottega", categoria, "bottega@example.com",
				"035123456", proprietario);
	}

	/** Verifica il costruttore con tutti i dati. */
	@Test
	void testCostruttore() {
		assertEquals(0, negozio.id);
		assertEquals("Bottega", negozio.nome);
		assertEquals(categoria, negozio.categoria);
		assertEquals("bottega@example.com", negozio.email);
		assertEquals("035123456", negozio.telefono);
		assertSame(proprietario, negozio.myProprietario);
	}

	/** Verifica i valori predefiniti del costruttore con il solo proprietario. */
	@Test
	void testCostruttoreSoloProprietario() {
		Negozio nuovo = new Negozio(proprietario);

		assertEquals(0, nuovo.id);
		assertEquals("undefined", nuovo.nome);
		assertNull(nuovo.categoria);
		assertEquals("undefined", nuovo.email);
		assertEquals("undefined", nuovo.telefono);
		assertSame(proprietario, nuovo.myProprietario);
	}

	/** Verifica l'aggiornamento dei dati senza cambiare il proprietario. */
	@Test
	void testSetNegozio() {
		negozio.setNegozio("Emporio", null, "emporio@example.com", "035654321");

		assertEquals("Emporio", negozio.nome);
		assertNull(negozio.categoria);
		assertEquals("emporio@example.com", negozio.email);
		assertEquals("035654321", negozio.telefono);
		assertSame(proprietario, negozio.myProprietario);
	}

	/** Verifica l'impostazione dell'identificativo. */
	@Test
	void testSetId() {
		negozio.setId(5);
		assertEquals(5, negozio.id);
	}

	/** Verifica l'impostazione del nome. */
	@Test
	void testSetNome() {
		negozio.setNome("Emporio");
		assertEquals("Emporio", negozio.nome);
	}

	/** Verifica l'impostazione della categoria. */
	@Test
	void testSetCategoria() {
		Negozio nuovo = new Negozio(proprietario);
		nuovo.setCategoria(categoria);
		assertEquals(categoria, nuovo.categoria);
	}

	/** Verifica l'impostazione dell'email. */
	@Test
	void testSetEmail() {
		negozio.setEmail("nuova@example.com");
		assertEquals("nuova@example.com", negozio.email);
	}

	/** Verifica l'impostazione del telefono. */
	@Test
	void testSetTelefono() {
		negozio.setTelefono("035999999");
		assertEquals("035999999", negozio.telefono);
	}

	/** Verifica il cambio di proprietario. */
	@Test
	void testSetMyProprietario() {
		Commerciante altro = new Commerciante();
		negozio.setMyProprietario(altro);
		assertSame(altro, negozio.myProprietario);
	}
}