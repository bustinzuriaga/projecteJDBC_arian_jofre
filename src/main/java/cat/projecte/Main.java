package cat.projecte;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    
	private final View view = new View();
	private final SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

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

	private void login() {
		/* 
		Validar usuari: 
			nom, cognoms i contrasenya iguals a un dels usuaris de la BBDD
		*/
	}

	private void register() {
		/*
		Validar les dades
			nom, cognom i contrasenya: mínim 4 lletres
			evitar repeticions validant DNI
			la contrasenya es guarda encriptada
		*/
	}

	private void llistarUsuaris() {
		// LLISTAR ELS USUARIS ¿?
	}

	// requisits: haver fet login abans
	private void editarPerfil() {
		/*
		Validar si has fet login
			El DNI no es pot modificar
		*/
	}

	private void eliminarPerfil() {
		// Confirmar si es vol eliminar el perfil
		// (mirar lo de eliminació en cascada)
	}





	






	// TASCA SPORTS:

/*
	private void addEsport() {
		Esport esport = view.EsportForm();
		Transaction transaction = null;
		try (Session session = sessionFactory.openSession()) {
			transaction = session.beginTransaction();
			session.persist(esport);
			transaction.commit();
			view.missatge("Esport afegit correctament.");
		} catch (RuntimeException e) {
			rollback(transaction);
			throw e;
		}
	}

	private void addAtleta() {
		List<Esport> esports = getEsports();
		if (esports.isEmpty()) {
			view.missatge("Primer cal afegir un esport.");
			return;
		}

		String nom = view.DemanarNomAtleta();
		int esportId = view.DemanarEsport(esports);
		Transaction transaction = null;
		try (Session session = sessionFactory.openSession()) {
			transaction = session.beginTransaction();
			Esport esport = session.get(Esport.class, esportId);
			if (esport == null) {
				transaction.rollback();
				view.missatge("No existeix cap esport amb aquest ID.");
				return;
			}
			session.persist(new Atleta(nom, esport));
			transaction.commit();
			view.missatge("Atleta afegit correctament.");
		} catch (RuntimeException e) {
			rollback(transaction);
			throw e;
		}
	}

	private void listAtletesByEsport() {
		List<Esport> esports = getEsports();
		if (esports.isEmpty()) {
			view.missatge("No hi ha esports registrats.");
			return;
		}

		int esportId = view.DemanarEsportPerFiltrar(esports);
		try (Session session = sessionFactory.openSession()) {
			Esport esport = session.get(Esport.class, esportId);
			if (esport == null) {
				view.missatge("No existeix cap esport amb aquest ID.");
				return;
			}
			List<Atleta> atletes = session.createQuery(
					"from Atleta a where a.esport.cod = :esportId order by a.cod", Atleta.class)
					.setParameter("esportId", esportId)
					.getResultList();
			view.LlistaAtletes(atletes);
		}
	}

	private List<Esport> getEsports() {
		try (Session session = sessionFactory.openSession()) {
			return session.createQuery("from Esport order by cod", Esport.class).getResultList();
		}
	}

	private void rollback(Transaction transaction) {
		if (transaction != null && transaction.isActive()) {
			transaction.rollback();
		}
	}
		*/
}