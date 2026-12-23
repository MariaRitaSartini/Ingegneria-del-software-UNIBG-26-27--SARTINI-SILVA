package Test;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Ordine;

/**
 * Test di unità per la classe {@link Ordine}.
 * <p>
 * Verifica il costruttore, la modifica dello stato e quella
 * dell'indirizzo di consegna.
 * </p>
 */
class OrdineTest {

	/** Data usata per creare l'ordine. */
	private final Date data = Date.valueOf("2026-12-23");

	/** Ordine su cui vengono eseguiti i test. */
	private Ordine ordine;

	/** Crea un nuovo ordine prima di ogni test. */
	@BeforeEach
	void setUp() {
		ordine = new Ordine(1, data, "Via Roma 1", 10, 20);
	}

	/** Verifica l'inizializzazione dei campi e lo stato iniziale. */
	@Test
	void testCostruttore() {
		assertEquals(1, ordine.id);
		assertEquals(data, ordine.data);
		assertEquals(0, ordine.stato);
		assertEquals("Via Roma 1", ordine.indirizzo);
		assertEquals(10, ordine.idCliente);
		assertEquals(20, ordine.idNegozio);
	}

	/** Verifica la modifica dello stato dell'ordine. */
	@Test
	void testSetStato() {
		ordine.setStato(2);
		assertEquals(2, ordine.stato);
	}

	/** Verifica che l'indirizzo sia modificabile prima della consegna. */
	@Test
	void testSetAddressPrimaDellaConsegna() {
		for (int stato = 0; stato <= 2; stato++) {
			ordine.setStato(stato);
			ordine.setAddress("Via Po " + stato);
			assertEquals("Via Po " + stato, ordine.indirizzo);
		}
	}

	/** Verifica che l'indirizzo non cambi se l'ordine è consegnato. */
	@Test
	void testSetAddressOrdineConsegnato() {
		ordine.setStato(3);
		ordine.setAddress("Via Po 2");
		assertEquals("Via Roma 1", ordine.indirizzo);
	}
}