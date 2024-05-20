package studierende.business;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import studierende.persistence.Student;

@Service
public class StudentVerification {
	
	public boolean validateStudent(Student s) {
		// Überprüft, dass die entsprechenden Attribute des Studenten nicht leer sind
		if (s.getName() == null || !(validateEmail(s.getEmail())) || s.getStudienrichtung() == null
				|| s.getStandort() == null) {
			return false;
		}
		return true;
	}
	
	// Überprüft, ob die Studenten-Email-Adresse den Anforderungen passt
	public boolean validateEmail(String email) {
		final String EMAIL_PATTERN = "^[a-zA-Z]+\\.[a-zA-Z]+@students\\.fhnw\\.ch$";
		Pattern pattern = Pattern.compile(EMAIL_PATTERN);
		Matcher matcher = pattern.matcher(email);
		if (!matcher.matches()) {
			return false;
		}
		return matcher.matches();
	}

}
