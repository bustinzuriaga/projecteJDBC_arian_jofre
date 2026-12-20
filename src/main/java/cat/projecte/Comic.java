package cat.projecte;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "comics")
public class Comic implements Serializable {

	@Id
	@Column(name = "isbn")
	private String isbn;

	@Column(name = "nom")
	private String nom;

	@Column(name = "prestat")
	private boolean prestat;

	@OneToMany(mappedBy = "comic", cascade = CascadeType.ALL)
	private List<Prestec> prestecs = new ArrayList<>();

	@ManyToMany
	@JoinTable(
		name = "comics_autors",
		joinColumns = @JoinColumn(name = "isbn_comic"),
		inverseJoinColumns = @JoinColumn(name = "id_autor")
	)
	private List<Autor> autors = new ArrayList<>();

	public Comic() {
	}

	public Comic(String isbn, String nom, boolean prestat) {
		this.isbn = isbn;
		this.nom = nom;
		this.prestat = prestat;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public boolean isPrestat() {
		return prestat;
	}

	public void setPrestat(boolean prestat) {
		this.prestat = prestat;
	}

	public List<Prestec> getPrestecs() {
		return prestecs;
	}

	public void setPrestecs(List<Prestec> prestecs) {
		this.prestecs = prestecs;
	}

	public List<Autor> getAutors() {
		return autors;
	}

	public void setAutors(List<Autor> autors) {
		this.autors = autors;
	}
}
