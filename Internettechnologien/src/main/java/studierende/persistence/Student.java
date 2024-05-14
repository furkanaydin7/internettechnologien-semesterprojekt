package studierende.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Student {
	
	@Id // Definiert die Matrikelnummer als ID
	@GeneratedValue // Generiert die Matrikelnummer bei jedem Aufruf automatisch
	public Integer matrikelnr;
	public String name;
	public String email;
	public String studienrichtung;
	public String standort;
	public boolean deleted;
	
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
	
	

}
