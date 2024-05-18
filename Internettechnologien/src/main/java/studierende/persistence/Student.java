package studierende.persistence;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Student {
	
	@Id // Definiert die Matrikelnummer als ID
	@GeneratedValue // Generiert die Matrikelnummer bei jedem Aufruf automatisch
	private Integer matrikelnr;
	private String name;
	private String email;
	private String studienrichtung;
	private String standort;
	private boolean deleted;
	
	@ManyToOne 
	public Professor prof;
	
	public Integer getMatrikelnr() {
		return matrikelnr;
	}
	public void setMatrikelnr(Integer matrikelnr) {
		this.matrikelnr = matrikelnr;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getStudienrichtung() {
		return studienrichtung;
	}
	public void setStudienrichtung(String studienrichtung) {
		this.studienrichtung = studienrichtung;
	}
	public String getStandort() {
		return standort;
	}
	public void setStandort(String standort) {
		this.standort = standort;
	}
	public boolean isDeleted() {
		return deleted;
	}
	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}
	public Professor getProf() {
		return prof;
	}
	public void setProf(Professor prof) {
		this.prof = prof;
	}
	
	

}
