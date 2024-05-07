package studierende.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Professor {
	
	@Id @GeneratedValue
	private Integer persNr;
	private String name;
	private String email;
	private String modul;
	
	public Integer getPersNr() {
		return persNr;
	}
	public void setPersNr(Integer persNr) {
		this.persNr = persNr;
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
	public String getModul() {
		return modul;
	}
	public void setModul(String modul) {
		this.modul = modul;
	}
	
	

}
