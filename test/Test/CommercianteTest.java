package Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Commerciante;

/**
 * Test di unità per la classe {@link Commerciante}.
 */
class CommercianteTest {

	/** Commerciante su cui vengono eseguiti i test. */
	private Commerciante commerciante;

	/** Crea un nuovo commerciante prima di ogni test. */
	@BeforeEach
	void setUp() {
		commerciante = new Commerciante("Mario", "Rossi", "mario.rossi@example.com",
				"Via Roma 1", "3331234567", 1);
	}

	/** Verifica l'inizializzazione dei dati e del negozio. */
	@Test
	void testCostruttore() {
		assertEquals("Mario", commerciante.getNome());
		assertEquals("Rossi", commerciante.getCognome());
		assertEquals("mario.rossi@example.com", commerciante.getEmail());
		assertEquals("3331234567", commerciante.getTelefono());
		assertEquals(1, commerciante.getId());
		assertEquals(List.of("Via Roma 1"), commerciante.indirizzi);
		assertNotNull(commerciante.myNegozio);
	}

	/** Verifica che il costruttore vuoto crei comunque il negozio. */
	@Test
	void testCostruttoreVuoto() {
		Commerciante vuoto = new Commerciante();

		assertNotNull(vuoto.myNegozio);
		assertNull(vuoto.indirizzi);
	}

	/** Verifica che i dati vengano aggiornati e gli indirizzi sostituiti. */
	@Test
	void testSetCommerciante() {
		commerciante.setCommerciante("Anna", "Verdi", "anna@example.com",
				"Via Po 2", "3479876543", 2);

		assertEquals("Anna", commerciante.getNome());
		assertEquals("Verdi", commerciante.getCognome());
		assertEquals("anna@example.com", commerciante.getEmail());
		assertEquals("3479876543", commerciante.getTelefono());
		assertEquals(2, commerciante.getId());
		assertEquals(List.of("Via Po 2"), commerciante.indirizzi);
	}

	/** Verifica l'impostazione del nome utente. */
	@Test
	void testSetUsername() {
		commerciante.setUsername("mrossi");
		assertEquals("mrossi", commerciante.getUsername());
	}
	
	/** Verifica l'impostazione dell'identificativo del negozio. */
	@Test
	void testSetIdNegozio() {
		commerciante.setIdNegozio(5);
		assertEquals(5, commerciante.myNegozio.id);
	}
}