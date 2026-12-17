package cat.projecte;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name="usuaris")
public class Usuari implements Serializable {

	@Id
	@Column(name = "dni")
	private String dni;

	@Column(name = "nom")
	private String nom;

	@Column(name = "cognoms")
	private String cognoms;

	@Column(name = "contrasenya")
	private String contrasenya;

	public Usuari() {
	}

	public Usuari(String dni, String nom, String cognoms, String contrasenya) {
		this.dni = dni;
		this.nom = nom;
		this.cognoms = cognoms;
		this.contrasenya = contrasenya;
	}

	public String getDni() {
		return dni;
	}

	public String getNom() {
		return nom;
	}

	public String getCognoms() {
		return cognoms;
	}

	public String getContrasenya() {
		return contrasenya;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public void setCognoms(String cognoms) {
		this.cognoms = cognoms;
	}

	public void setContrasenya(String contrasenya) {
		this.contrasenya = contrasenya;
	}

}
