package studierende.services;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import studierende.business.StudentVerification;
import studierende.persistence.Professor;
import studierende.persistence.ProfessorRepository;
import studierende.persistence.Student;
import studierende.persistence.StudierendenRepository;

@RestController
public class StudierendenCrudService {
	
	@Autowired
	private StudierendenRepository studierendenRepository;
	
	@Autowired
	private ProfessorRepository professorRepository;
	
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
		List<Professor> professors = professorRepository.findAll();
		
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
		
		// Ein Professor wird zufällig einem Studenten zugewiesen
		if (!professors.isEmpty()) {
			Random random = new Random();
			Professor randomProf = professors.get(random.nextInt(professors.size()));
			s.setProf(randomProf);
		}
		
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
		List<Professor> professors = professorRepository.findAll();
		
		s.setName(student.getName());
		s.setEmail(student.getEmail());
		s.setStudienrichtung(student.getStudienrichtung());
		s.setStandort(student.getStandort());
		s.setDeleted(false);
		
		// Ein Professor wird zufällig einem Studenten zugewiesen
		if (!professors.isEmpty()) {
			Random random = new Random();
			Professor randomProf = professors.get(random.nextInt(professors.size()));
			s.setProf(randomProf);
		}
		
		// Verifiziert, ob die neuen Daten den Anforderungen passen
		if (studentVerification.validateStudent(s)) {
			studierendenRepository.save(s);
			return s;
		}
		else {
			return null;
		}
	}

}
