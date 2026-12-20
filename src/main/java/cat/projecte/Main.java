package cat.projecte;

import java.security.GeneralSecurityException;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class Main {

	private final View view = new View();
	private final SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
	private Usuari usuariLoguejat = null;

	public static void main(String[] args) {
		try {
			new Main().init();
		} finally {
			HibernateUtil.getSessionFactory().close();
		}
	}

	private void init() {
		String option;
		do {
			option = view.mainMenu();
			try {
				switch (option) {
					case "1":
						login();
						if (usuariLoguejat != null) {
							menuUsuariLoguejat();
						}
						break;
					case "2":
						register();
						break;
					case "0":
						break;
					case "#":
						llistarUsuaris();
						break;
					default:
						view.missatge("Opció no vàlida.");
				}
			} catch (RuntimeException e) {
				view.missatge("Error de Hibernate: " + e.getMessage());
			}
		} while (!option.equals("0"));
	}

	private void menuUsuariLoguejat() {
		String option = view.menuPerfil(usuariLoguejat);
		try {
			switch (option) {
				case "1":
					editarPerfil();
					break;
				case "2":
					eliminarPerfil();
					break;
				default:
					view.missatge("Opció no vàlida.");
			}
		} catch (RuntimeException e) {
			view.missatge("Error de Hibernate: " + e.getMessage());
		}
		usuariLoguejat = null;
	}

	private void login() {
		String[] dades = view.loginForm();
		String nom = dades[0];
		String passPlana = dades[1];

		try (Session session = sessionFactory.openSession()) {
			List<Usuari> candidats = session.createQuery(
					"from Usuari u where u.nom = :nom",
					Usuari.class)
					.setParameter("nom", nom)
					.getResultList();

			for (Usuari u : candidats) {
				if (Passwords.verificar(passPlana.toCharArray(), u.getContrasenya())) {
					usuariLoguejat = u;
					view.missatge("Login correcte");
					return;
				}
			}
			view.missatge("Login incorrecte");
		} catch (GeneralSecurityException e) {
			view.missatge("Error de seguretat: " + e.getMessage());
		}
	}

	private void register() {
		Usuari nou = view.registreForm();

		if (nou.getDni().isEmpty() || nou.getNom().length() < 4 || nou.getContrasenya().length() < 4) {
			view.missatge("Error: El DNI és obligatori i el nom i la contrasenya han de tenir mínim 4 lletres.");
			return;
		}

		Transaction transaction = null;
		try (Session session = sessionFactory.openSession()) {
			if (session.get(Usuari.class, nou.getDni()) != null) {
				view.missatge("Error: Aquest DNI ja està registrat.");
				return;
			}

			nou.setContrasenya(Passwords.hash(nou.getContrasenya().toCharArray()));

			transaction = session.beginTransaction();
			session.persist(nou);
			transaction.commit();
			view.missatge("Usuari registrat correctament.");
		} catch (GeneralSecurityException e) {
			view.missatge("Error encriptant la contrasenya: " + e.getMessage());
		} catch (RuntimeException e) {
			rollback(transaction);
			throw e;
		}
	}

	private void llistarUsuaris() {
		try (Session session = sessionFactory.openSession()) {
			List<Usuari> usuaris = session.createQuery("from Usuari order by nom", Usuari.class).getResultList();
			view.llistaUsuaris(usuaris);
		}
	}

	private void editarPerfil() {
		if (usuariLoguejat == null) {
			view.missatge("Has d'haver fet login abans.");
			return;
		}

		String[] dades = view.editarPerfilForm(usuariLoguejat);
		String nouNom = dades[0];
		String nousCognoms = dades[1];
		String novaPass = dades[2];

		if (nouNom.length() < 4 || novaPass.length() < 4) {
			view.missatge("Error: El nom i la contrasenya han de tenir mínim 4 lletres.");
			return;
		}

		Transaction transaction = null;
		try (Session session = sessionFactory.openSession()) {
			String passEncriptada = Passwords.hash(novaPass.toCharArray());

			transaction = session.beginTransaction();
			usuariLoguejat.setNom(nouNom);
			usuariLoguejat.setCognoms(nousCognoms);
			usuariLoguejat.setContrasenya(passEncriptada);

			usuariLoguejat = session.merge(usuariLoguejat);
			transaction.commit();
			view.missatge("Perfil modificat correctament.");
		} catch (GeneralSecurityException e) {
			view.missatge("Error encriptant la contrasenya: " + e.getMessage());
		} catch (RuntimeException e) {
			rollback(transaction);
			throw e;
		}
	}

	private void eliminarPerfil() {
		if (usuariLoguejat == null) {
			view.missatge("Has d'haver fet login abans.");
			return;
		}

		if (!view.confirmarEliminacio()) {
			view.missatge("Eliminació cancel·lada.");
			return;
		}

		Transaction transaction = null;
		try (Session session = sessionFactory.openSession()) {
			transaction = session.beginTransaction();
			Usuari usuari = session.get(Usuari.class, usuariLoguejat.getDni());
			if (usuari != null) {
				session.remove(usuari);
			}
			transaction.commit();
			usuariLoguejat = null;
			view.missatge("Perfil eliminat correctament.");
		} catch (RuntimeException e) {
			rollback(transaction);
			throw e;
		}
	}

	private void rollback(Transaction transaction) {
		if (transaction != null && transaction.isActive()) {
			transaction.rollback();
		}
	}
}