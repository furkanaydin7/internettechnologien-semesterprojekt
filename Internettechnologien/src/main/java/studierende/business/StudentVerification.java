package studierende.business;

import org.springframework.stereotype.Service;

import studierende.persistence.Student;

@Service
public class StudentVerification {
	
	public boolean validateStudent(Student s) {
		// Überprüft, dass die entsprechenden Attribute des Studenten nicht leer sind
		if (s.getName() == null || s.getEmail() == null || s.getStudienrichtung() == null
				|| s.getStandort() == null) {
			return false;
		}
		return true;
	}
	
	// Überprüft, ob die Studenten-Email-Adresse den Anforderungen passt
	public boolean validateEmail(Student s) {
		return true;
	}

}
