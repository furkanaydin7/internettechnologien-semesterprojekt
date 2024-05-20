package studierende.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import studierende.persistence.Student;
import studierende.persistence.StudierendenRepository;

// RestController stellt die Klasse als Rest Service bereit
@RestController
public class StudierendenListService {
	
	@Autowired
	private StudierendenRepository studierendenRepository;
	
	// Ruft alle Studenten ab
	@GetMapping(path = "/api/students", produces = "application/json")
	public List<Student> getStudierende(
			// Student kann nach dem Namen und der Studienrichtung gefiltert werden (optional).
			@RequestParam(required = false) String name,
			@RequestParam(required = false) String studienrichtung
			) {
		if (name == null) name = "";
        if (studienrichtung == null) studienrichtung = "";
        return studierendenRepository.findByNameContainingAndStudienrichtungContaining(name, studienrichtung);
	}

}
