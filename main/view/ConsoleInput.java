package view;

import java.util.Scanner;

/**
 * Utility per leggere l'input da console in modo robusto:
 * ripete la domanda finche' il dato inserito non e' valido.
 */
public class ConsoleInput {

	private final Scanner sc;

	public ConsoleInput(Scanner sc) {
		this.sc = sc;
	}

	/** Legge una riga (puo' essere vuota). */
	public String readLine(String prompt) {
		System.out.print(prompt);
		return sc.nextLine().trim();
	}

	/** Legge una stringa non vuota. */
	public String readNonEmpty(String prompt) {
		while (true) {
			String s = readLine(prompt);
			if (!s.isEmpty()) {
				return s;
			}
			System.out.println("Il campo non puo' essere vuoto.");
		}
	}

	/** Legge un intero qualsiasi. */
	public int readInt(String prompt) {
		while (true) {
			String s = readLine(prompt);
			try {
				return Integer.parseInt(s);
			} catch (NumberFormatException e) {
				System.out.println("Inserisci un numero intero valido.");
			}
		}
	}

	/** Legge un intero compreso tra min e max (estremi inclusi). */
	public int readInt(String prompt, int min, int max) {
		while (true) {
			int n = readInt(prompt);
			if (n >= min && n <= max) {
				return n;
			}
			System.out.println("Inserisci un numero tra " + min + " e " + max + ".");
		}
	}

	/** Legge un intero strettamente positivo. */
	public int readPositiveInt(String prompt) {
		while (true) {
			int n = readInt(prompt);
			if (n > 0) {
				return n;
			}
			System.out.println("Il valore deve essere maggiore di zero.");
		}
	}

	/** Chiede conferma (s/n). */
	public boolean readYesNo(String prompt) {
		while (true) {
			String s = readLine(prompt + " (s/n): ").toLowerCase();
			if (s.equals("s") || s.equals("si") || s.equals("sì")) {
				return true;
			}
			if (s.equals("n") || s.equals("no")) {
				return false;
			}
			System.out.println("Rispondi con 's' o 'n'.");
		}
	}
}