package cat.projecte;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "prestecs")
public class Prestec implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@ManyToOne
	@JoinColumn(name = "dni_usuari")
	private Usuari usuari;

	@ManyToOne
	@JoinColumn(name = "isbn_comic")
	private Comic comic;

	@Column(name = "data_inici_prestec")
	private LocalDate dataIniciPrestec;

	public Prestec() {
	}

	public Prestec(Usuari usuari, Comic comic, LocalDate dataIniciPrestec) {
		this.usuari = usuari;
		this.comic = comic;
		this.dataIniciPrestec = dataIniciPrestec;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Usuari getUsuari() {
		return usuari;
	}

	public void setUsuari(Usuari usuari) {
		this.usuari = usuari;
	}

	public Comic getComic() {
		return comic;
	}

	public void setComic(Comic comic) {
		this.comic = comic;
	}

	public LocalDate getDataIniciPrestec() {
		return dataIniciPrestec;
	}

	public void setDataIniciPrestec(LocalDate dataIniciPrestec) {
		this.dataIniciPrestec = dataIniciPrestec;
	}
}
