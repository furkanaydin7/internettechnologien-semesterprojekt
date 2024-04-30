package studierende;

public class Student {
	
	public int matrikelnr;
	public String name;
	public String email;
	public String studienrichtung;
	public String standort;
	public boolean deleted;
	
	public int getMatrikelnr() {
		return matrikelnr;
	}
	public void setMatrikelnr(int matrikelnummer) {
		this.matrikelnr = matrikelnummer;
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
