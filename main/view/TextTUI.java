package view;

import java.util.Scanner;

/** Punto di ingresso della text UI: scelta del ruolo. */
public class TextTUI {

	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			ConsoleInput in = new ConsoleInput(sc);

			boolean exit = false;
			while (!exit) {
				System.out.println("\n=== BENVENUTO ===");
				System.out.println("1) Sono un cliente");
				System.out.println("2) Sono un commerciante");
				System.out.println("0) Esci");
				int choice = in.readInt("Scelta: ", 0, 2);

				switch (choice) {
				case 1:
					new BuyerTUI(new BuyerView(), in).run();
					break;
				case 2:
					new VendorTUI(new VendorView(), in).run();
					break;
				default:
					exit = true;
				}
			}
			System.out.println("Arrivederci!");
		}
	}
}