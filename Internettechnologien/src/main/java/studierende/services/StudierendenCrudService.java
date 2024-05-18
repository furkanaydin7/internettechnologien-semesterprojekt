package studierende.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import studierende.business.StudentVerification;
import studierende.persistence.Student;
import studierende.persistence.StudierendenRepository;

@RestController
public class StudierendenCrudService {
	
	@Autowired
	private StudierendenRepository studierendenRepository;
	
	@Autowired
	private StudentVerification studentVerification;
	
	// Holt einen einzelnen Studenten mit der Matrikelnummer
	@GetMapping(path = "/api/student/{matrikelnr}", produces = "application/json")
	public Student getStudent(@PathVariable int matrikelnr) {
		return studierendenRepository.findById(matrikelnr).get();
	}
	
	// Erlaubt, einen Studenteneintrag zu löschen mit DELETE
	@DeleteMapping(path = "/api/student/{matrikelnr}", produces = "application/json")
	public boolean deleteStudent(@PathVariable int matrikelnr) {
		Student s = studierendenRepository.findById(matrikelnr).get();
		if (s == null) {
			return false;
		}
		s.setDeleted(true);
		// Löscht Eintrag aus der Datenbank
		studierendenRepository.deleteById(s.getMatrikelnr());
		return true;
	}
	
	// Erlaubt, einen Studenten abzuändern mit PUT
	@PutMapping(path = "/api/student/{matrikelnr}", produces = "application/json")
	public boolean updateStudent(@PathVariable int matrikelnr, @RequestBody Student student) {
		Student s = studierendenRepository.findById(matrikelnr).get();
		if (s == null) {
			return false;
		}
		s.setName(student.getName());
		// Überprüft, ob die Email-Adresse die Anforderungen erfüllt
		if (studentVerification.validateEmail(student.getEmail())) {
			s.setEmail(student.getEmail());
		}
		s.setStudienrichtung(student.getStudienrichtung());
		s.setStandort(student.getStandort());
		s.setDeleted(student.isDeleted());
		
		// Verifiziert, ob die neuen Daten den Anforderungen passen
		if (studentVerification.validateStudent(s)) {
			studierendenRepository.save(s);
			return true;
		}
		else {
			return false;
		}
	}
	
	// Erlaubt, einen neuen Studenten hinzuzufügen mit POST
	@PostMapping(path = "/api/student/", produces = "application/json")
	public Student createStudent(@RequestBody Student student) {
		Student s = new Student();
		
		s.setName(student.getName());
		if (studentVerification.validateEmail(student.getEmail())) {
			s.setEmail(student.getEmail());
		}
		s.setStudienrichtung(student.getStudienrichtung());
		s.setStandort(student.getStandort());
		s.setDeleted(false);
		
		if (studentVerification.validateStudent(s)) {
			studierendenRepository.save(s);
			return s;
		}
		else {
			return null;
		}
	}

}
