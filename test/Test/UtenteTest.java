package Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Utente;

class UtenteTest {

	/** Sottoclasse concreta usata per istanziare {@link Utente}. */
	private static class UtenteConcreto extends Utente {
		UtenteConcreto() {
			super();
		}

		UtenteConcreto(String nome, String cognome, String email, String indirizzo, String telefono, int id) {
			super(nome, cognome, email, indirizzo, telefono, id);
		}
	}

	/** Utente su cui vengono eseguiti i test. */
	private Utente utente;

	/** Crea un nuovo utente prima di ogni test. */
	@BeforeEach
	void setUp() {
		utente = new UtenteConcreto("Mario", "Rossi", "mario.rossi@example.com",
				"Via Roma 1", "3331234567", 1);
	}

	/** Verifica che il costruttore inizializzi correttamente i campi. */
	@Test
	void testCostruttore() {
		assertEquals("Mario", utente.getNome());
		assertEquals("Rossi", utente.getCognome());
		assertEquals("mario.rossi@example.com", utente.getEmail());
		assertEquals("3331234567", utente.getTelefono());
		assertEquals(1, utente.getId());
		assertEquals(List.of("Via Roma 1"), utente.getIndirizzi());
		assertNull(utente.getUsername());
	}

	/** Verifica che il costruttore vuoto lasci nulla la lista degli indirizzi. */
	@Test
	void testCostruttoreVuoto() {
		Utente vuoto = new UtenteConcreto();

		assertNull(vuoto.getIndirizzi());
		assertThrows(NullPointerException.class, () -> vuoto.addIndirizzo("Via Po 2"));
	}

	/** Verifica la modifica del nome. */
	@Test
	void testSetNome() {
		utente.setNome("Luigi");
		assertEquals("Luigi", utente.getNome());
	}

	/** Verifica la modifica del cognome. */
	@Test
	void testSetCognome() {
		utente.setCognome("Verdi");
		assertEquals("Verdi", utente.getCognome());
	}

	/** Verifica la modifica dell'email. */
	@Test
	void testSetEmail() {
		utente.setEmail("nuova@example.com");
		assertEquals("nuova@example.com", utente.getEmail());
	}

	/** Verifica che cambi il telefono e che l'email resti invariata. */
	@Test
	void testSetTelefono() {
		utente.setTelefono("3479876543");

		assertEquals("3479876543", utente.getTelefono());
		assertEquals("mario.rossi@example.com", utente.getEmail());
	}

	/** Verifica che un nuovo indirizzo venga aggiunto in coda. */
	@Test
	void testAddIndirizzo() {
		utente.addIndirizzo("Via Po 2");
		assertEquals(List.of("Via Roma 1", "Via Po 2"), utente.getIndirizzi());
	}

	/** Verifica la rimozione di un indirizzo presente. */
	@Test
	void testRemoveIndirizzo() {
		utente.addIndirizzo("Via Po 2");
		utente.removeIndirizzo("Via Roma 1");

		assertEquals(List.of("Via Po 2"), utente.getIndirizzi());
	}

	/** Verifica che venga rimossa soltanto la prima occorrenza. */
	@Test
	void testRemoveIndirizzoDuplicato() {
		utente.addIndirizzo("Via Po 2");
		utente.addIndirizzo("Via Roma 1");
		utente.removeIndirizzo("Via Roma 1");

		assertEquals(List.of("Via Po 2", "Via Roma 1"), utente.getIndirizzi());
	}

	/** Verifica che rimuovere un indirizzo assente non modifichi la lista. */
	@Test
	void testRemoveIndirizzoInesistente() {
		utente.removeIndirizzo("Via Milano 3");
		assertEquals(List.of("Via Roma 1"), utente.getIndirizzi());
	}
}

