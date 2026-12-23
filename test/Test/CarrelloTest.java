package Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Carrello;

/**
 * Test di unità per la classe {@link Carrello}.
 * <p>
 * Verifica la creazione del carrello, l'aggiunta e la rimozione dei prodotti.
 * </p>
 */
class CarrelloTest {

	/** Carrello su cui vengono eseguiti i test. */
	private Carrello carrello;

	/** Crea un carrello vuoto prima di ogni test. */
	@BeforeEach
	void setUp() {
		carrello = new Carrello();
	}

	/** Verifica che un nuovo carrello sia vuoto. */
	@Test
	void testCarrelloVuoto() {
		assertTrue(carrello.prodotti.isEmpty());
	}

	/** Verifica l'aggiunta di un prodotto. */
	@Test
	void testAddToChart() {
		carrello.addToChart(1, 3);
		assertEquals(Map.of(1, 3), carrello.prodotti);
	}

	/** Verifica l'aggiunta di prodotti diversi. */
	@Test
	void testAddToChartPiuProdotti() {
		carrello.addToChart(1, 3);
		carrello.addToChart(2, 5);
		assertEquals(Map.of(1, 3, 2, 5), carrello.prodotti);
	}

	/** Verifica che riaggiungere un prodotto ne sostituisca la quantità. */
	@Test
	void testAddToChartSostituisceQuantita() {
		carrello.addToChart(1, 3);
		carrello.addToChart(1, 2);
		assertEquals(Map.of(1, 2), carrello.prodotti);
	}

	/** Verifica la rimozione di una parte delle unità. */
	@Test
	void testRemoveFromChartParziale() {
		carrello.addToChart(1, 5);
		carrello.removeFromChart(1, 2);
		assertEquals(Map.of(1, 3), carrello.prodotti);
	}

	/** Verifica che rimuovendo tutte le unità il prodotto venga cancellato. */
	@Test
	void testRemoveFromChartTotale() {
		carrello.addToChart(1, 5);
		carrello.removeFromChart(1, 5);
		assertFalse(carrello.prodotti.containsKey(1));
	}

	/** Verifica che non si possano rimuovere più unità di quelle presenti. */
	@Test
	void testRemoveFromChartTroppeUnita() {
		carrello.addToChart(1, 2);
		carrello.removeFromChart(1, 5);
		assertEquals(Map.of(1, 2), carrello.prodotti);
	}

	/** Verifica che rimuovere un prodotto assente generi un'eccezione. */
	@Test
	void testRemoveFromChartProdottoAssente() {
		assertThrows(NullPointerException.class, () -> carrello.removeFromChart(99, 1));
	}
}