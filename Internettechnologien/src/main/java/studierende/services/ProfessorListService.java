package studierende.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import studierende.persistence.Professor;
import studierende.persistence.ProfessorRepository;

@RestController
public class ProfessorListService {
	
	@Autowired
	private ProfessorRepository professorRepository;
	
	// Ruft alle Professoren ab
	@GetMapping(path = "/api/professors", produces = "application/json")
	public List<Professor> getProfessors() {
		return professorRepository.findAll();
	}

}
