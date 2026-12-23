package Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Observer;
import model.Operazioni;
import model.Prodotto;

/**
 * Test di unità per la classe {@link Prodotto}.
 */
class ProdottoTest {

	/** Prodotto su cui vengono eseguiti i test. */
	private Prodotto prodotto;

	/** Messaggi ricevuti dall'observer di prova. */
	private List<String> messaggi;

	/** Observer di prova che registra i messaggi ricevuti. */
	private Observer observer;

	/** Crea un prodotto con un observer prima di ogni test. */
	@BeforeEach
	void setUp() {
		prodotto = new Prodotto(1, "Libro", "Romanzo", 20.0, false, 10, 5);
		messaggi = new ArrayList<>();
		observer = e -> messaggi.add(e.messaggio);
		prodotto.addObserver(observer);
	}

	/** Verifica l'inizializzazione dei campi. */
	@Test
	void testCostruttore() {
		assertEquals(1, prodotto.id);
		assertEquals("Libro", prodotto.getNome());
		assertEquals("Romanzo", prodotto.descrizione);
		assertEquals(20.0, prodotto.prezzo);
		assertFalse(prodotto.availability);
		assertEquals(10, prodotto.quantity);
		assertEquals(5, prodotto.idNegozio);
	}

	/** Verifica che un acquisto riduca la quantità e notifichi. */
	@Test
	void testAcquisto() {
		prodotto.setQuantity(Operazioni.ACQUISTO, 3);

		assertEquals(7, prodotto.quantity);
		assertEquals(List.of("QUANTITA' IN DIMINUZIONE!"), messaggi);
	}

	/** Verifica che un rifornimento aumenti la quantità e notifichi. */
	@Test
	void testRestock() {
		prodotto.setQuantity(Operazioni.RESTOCK, 3);

		assertEquals(13, prodotto.quantity);
		assertEquals(List.of("PRODOTTO RIFORNITO!"), messaggi);
	}

	/** Verifica i setter che non generano notifiche. */
	@Test
	void testSetterSemplici() {
		prodotto.setId(2);
		prodotto.setNome("Penna");
		prodotto.setDescrizione("Blu");
		prodotto.setQuantity(4);
		prodotto.setIdNegozio(8);

		assertEquals(2, prodotto.id);
		assertEquals("Penna", prodotto.getNome());
		assertEquals("Blu", prodotto.descrizione);
		assertEquals(4, prodotto.quantity);
		assertEquals(8, prodotto.idNegozio);
		assertTrue(messaggi.isEmpty());
	}

	/** Verifica che un prezzo più basso generi la notifica di sconto. */
	@Test
	void testSetPrezzoScontato() {
		prodotto.setPrezzo(15.0);

		assertEquals(15.0, prodotto.prezzo);
		assertEquals(List.of("PRODOTTO IN SCONTO!"), messaggi);
	}

	/** Verifica che un prezzo uguale o più alto non generi notifiche. */
	@Test
	void testSetPrezzoNonScontato() {
		prodotto.setPrezzo(20.0);
		prodotto.setPrezzo(25.0);

		assertEquals(25.0, prodotto.prezzo);
		assertTrue(messaggi.isEmpty());
	}

	/** Verifica la notifica quando il prodotto diventa disponibile. */
	@Test
	void testSetAvailabilityTrue() {
		prodotto.setAvailability(true);

		assertTrue(prodotto.availability);
		assertEquals(List.of("PRODOTTO DISPONIBILE!"), messaggi);
	}

	/** Verifica che l'indisponibilità non generi notifiche. */
	@Test
	void testSetAvailabilityFalse() {
		prodotto.setAvailability(false);

		assertFalse(prodotto.availability);
		assertTrue(messaggi.isEmpty());
	}

	/** Verifica che lo stesso observer non venga registrato due volte. */
	@Test
	void testAddObserverDuplicato() {
		prodotto.addObserver(observer);
		prodotto.setQuantity(Operazioni.RESTOCK, 1);

		assertEquals(1, messaggi.size());
	}

	/** Verifica che un observer rimosso non riceva più notifiche. */
	@Test
	void testRemoveObserver() {
		prodotto.removeObserver(observer);
		prodotto.setQuantity(Operazioni.RESTOCK, 1);

		assertTrue(messaggi.isEmpty());
	}
}