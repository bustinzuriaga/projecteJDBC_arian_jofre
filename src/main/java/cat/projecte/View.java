package cat.projecte;

import java.util.List;
import java.util.Scanner;

public class View {
	private final Scanner sc = new Scanner(System.in);

	public String mainMenu() {
		System.out.println("\n===MENÚ INICIAL===");
		System.out.println("1. Login");
		System.out.println("2. Registre");
		System.out.println("0. Sortir");
		System.out.print("Opció: ");
		return sc.nextLine();
	}

	public String menuPerfil(Usuari usuari) {
		System.out.println("\n===PERFIL DE " + usuari.getNom() + "===");
		System.out.println("1. Edició del perfil");
		System.out.println("2. Eliminar perfil");
		System.out.print("Opció: ");
		return sc.nextLine();
	}

	public Usuari registreForm() {
		System.out.println("\n===REGISTRE D'USUARI===");
		System.out.print("DNI: ");
		String dni = sc.nextLine();
		System.out.print("Nom (mínim 4 lletres): ");
		String nom = sc.nextLine();
		System.out.print("Cognoms: ");
		String cognoms = sc.nextLine();
		System.out.print("Contrasenya (mínim 4 lletres): ");
		String contrasenya = sc.nextLine();
		return new Usuari(dni, nom, cognoms, contrasenya);
	}

	public String[] loginForm() {
		System.out.println("\n===LOGIN===");
		System.out.print("Nom: ");
		String nom = sc.nextLine();
		System.out.print("Contrasenya: ");
		String contrasenya = sc.nextLine();
		return new String[] { nom, contrasenya };
	}

	public String[] editarPerfilForm(Usuari actual) {
		System.out.println("\n===EDICIÓ DEL PERFIL (DNI: " + actual.getDni() + " - No es pot modificar)===");
		System.out.print("Nou nom (mínim 4 lletres): ");
		String nom = sc.nextLine();
		System.out.print("Nous cognoms: ");
		String cognoms = sc.nextLine();
		System.out.print("Nova contrasenya (mínim 4 lletres): ");
		String contrasenya = sc.nextLine();
		return new String[] { nom, cognoms, contrasenya };
	}

	public boolean confirmarEliminacio() {
		System.out.print("Escriu \"confirmar\" per eliminar el teu perfil: ");
		String resposta = sc.nextLine();
		return resposta.equals("confirmar");
	}

	public void llistaUsuaris(List<Usuari> list) {
		System.out.println("\n===LLISTAT D'USUARIS===");
		if (list.isEmpty()) {
			System.out.println("No hi ha usuaris registrats.");
			return;
		}
		for (Usuari u : list) {
			System.out.println("DNI: " + u.getDni() + "\tNom: " + u.getNom() + "\tCognoms: " + u.getCognoms());
		}
	}

	public void missatge(String message) {
		System.out.println(message);
	}
}