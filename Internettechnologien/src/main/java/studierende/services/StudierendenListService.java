package studierende.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import studierende.persistence.Student;
import studierende.persistence.StudierendenRepository;

@RestController
public class StudierendenListService {
	
	@Autowired
	private StudierendenRepository studierendenRepository;
	
	@GetMapping(path = "/api/students", produces = "application/json")
	public List<Student> getStudierende(
			// Student kann nach dem Namen und der Studienrichtung gefiltert werden (optional).
			@RequestParam(required = false) String name,
			@RequestParam(required = false) String studienrichtung
			) {
		return studierendenRepository.findAll();
	}

}
