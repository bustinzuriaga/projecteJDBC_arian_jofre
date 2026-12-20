package cat.projecte;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;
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

	@OneToMany(mappedBy = "usuari", cascade = CascadeType.ALL)
	private List<Prestec> prestecs = new ArrayList<>();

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

	public List<Prestec> getPrestecs() {
		return prestecs;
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

	public void setPrestecs(List<Prestec> prestecs) {
		this.prestecs = prestecs;
	}

}
