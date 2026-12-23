package Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import model.Prodotto;

import model.Cliente;

/**
 * Test di unità per la classe {@link Cliente}.
 */
class ClienteTest {

	/** Cliente su cui vengono eseguiti i test. */
	private Cliente cliente;

	/** Crea un nuovo cliente prima di ogni test. */
	@BeforeEach
	void setUp() {
		cliente = new Cliente("Mario", "Rossi", "mario.rossi@example.com",
				"Via Roma 1", "3331234567", 1);
	}

	/** Verifica l'inizializzazione dei dati, del carrello e dei preferiti. */
	@Test
	void testCostruttore() {
		assertEquals("Mario", cliente.getNome());
		assertEquals("Rossi", cliente.getCognome());
		assertEquals("mario.rossi@example.com", cliente.getEmail());
		assertEquals("3331234567", cliente.getTelefono());
		assertEquals(1, cliente.getId());
		assertEquals(List.of("Via Roma 1"), cliente.indirizzi);
		assertTrue(cliente.myChart.prodotti.isEmpty());
		assertTrue(cliente.preferiti.isEmpty());
	}

	/** Verifica che il costruttore vuoto crei soltanto il carrello. */
	@Test
	void testCostruttoreVuoto() {
		Cliente vuoto = new Cliente();

		assertNotNull(vuoto.myChart);
		assertNull(vuoto.preferiti);
		assertNull(vuoto.indirizzi);
	}

	/** Verifica l'impostazione del nome utente. */
	@Test
	void testSetUsername() {
		cliente.setUsername("mrossi");
		assertEquals("mrossi", cliente.getUsername());
	}

	/** Verifica l'aggiunta di un indirizzo alla lista. */
	@Test
	void testAddIndirizzo() {
		cliente.addIndirizzo("Via Po 2");
		assertEquals(List.of("Via Roma 1", "Via Po 2"), cliente.indirizzi);
	}
	
	/** Verifica l'impostazione dell'identificativo. */
	@Test
	void testSetId() {
		cliente.setId(7);
		assertEquals(7, cliente.getId());
	}

	/** Verifica l'aggiornamento di tutti i dati del cliente. */
	@Test
	void testSetCliente() {
		cliente.setCliente("Anna", "Verdi", "anna@example.com",
				"Via Po 2", "3479876543", 2);

		assertEquals("Anna", cliente.getNome());
		assertEquals("Verdi", cliente.getCognome());
		assertEquals("anna@example.com", cliente.getEmail());
		assertEquals("3479876543", cliente.getTelefono());
		assertEquals(2, cliente.getId());
		assertEquals(List.of("Via Roma 1", "Via Po 2"), cliente.indirizzi);
		assertTrue(cliente.preferiti.isEmpty());
	}
	
	/** Verifica l'aggiunta e la rimozione di un preferito. */
	@Test
	void testPreferiti() {
		Prodotto p = new Prodotto(1, "Libro", "Romanzo", 20.0, true, 10, 5);

		cliente.addFavourite(p);
		assertEquals(List.of(p), cliente.preferiti);

		cliente.removeFavourite(p);
		assertTrue(cliente.preferiti.isEmpty());
	}

	/** Verifica che il cliente riceva una sola notifica di sconto. */
	@Test
	void testUpdate() {
		Prodotto p = new Prodotto(1, "Libro", "Romanzo", 20.0, true, 10, 5);
		cliente.addFavourite(p);

		PrintStream originale = System.out;
		ByteArrayOutputStream output = new ByteArrayOutputStream();
		System.setOut(new PrintStream(output));
		try {
			p.setPrezzo(15.0);
		} finally {
			System.setOut(originale);
		}

		assertEquals("Ciao Mario, Libro: PRODOTTO IN SCONTO!",
				output.toString().trim());
	}
}