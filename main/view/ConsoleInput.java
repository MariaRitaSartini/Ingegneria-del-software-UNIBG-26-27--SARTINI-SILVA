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

	/** Legge un numero decimale strettamente positivo (accetta anche la virgola, es. 12,50). */
	public double readPositiveDouble(String prompt) {
		while (true) {
			String s = readLine(prompt).replace(',', '.');
			try {
				double d = Double.parseDouble(s);
				if (d > 0 && !Double.isInfinite(d)) {
					return d;
				}
				System.out.println("Il valore deve essere maggiore di zero.");
			} catch (NumberFormatException e) {
				System.out.println("Inserisci un numero valido (es. 12.50).");
			}
		}
	}

	/** Legge un intero >= 0. */
	public int readNonNegativeInt(String prompt) {
		while (true) {
			int n = readInt(prompt);
			if (n >= 0) {
				return n;
			}
			System.out.println("Il valore non puo' essere negativo.");
		}
	}
}