package studierende.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import studierende.persistence.Professor;
import studierende.persistence.ProfessorRepository;

@RestController
public class ProfessorCrudService {
	
	@Autowired
	private ProfessorRepository professorRepository;
	
	// Holt einen einzelnen Professor mit der Personalnummer
	@GetMapping(path = "/api/professor/{persNr}", produces = "application/json")
	public Professor getProfessor(@PathVariable int persnr) {
		return professorRepository.findById(persnr).get();
	}
	
	// Erlaubt, einen Professoreintrag zu löschen mit DELETE
	@DeleteMapping(path = "/api/professor/{persNr}", produces = "application/json")
	public boolean deleteProfessor(@PathVariable int persnr) {
		Professor p = professorRepository.findById(persnr).get();
		if (p == null) {
			return false;
		}
		// Löscht Eintrag aus der Datenbank
		professorRepository.deleteById(p.getPersNr());
		return true;
	}
	
	// Erlaubt, einen Professor abzuändern mit PUT
	@PutMapping(path = "/api/professor/{persNr}", produces = "application/json")
	public boolean updateProfessor(@PathVariable int persnr, @RequestBody Professor professor) {
		Professor p = professorRepository.findById(persnr).get();
		if (p == null) {
			return false;
		}
		p.setName(professor.getName());
		p.setEmail(professor.getEmail());
		p.setModul(professor.getModul());
		
		professorRepository.save(p);
		return true;
	}
	
	// Erlaubt, einen neuen Professor hinzuzufügen mit POST
	@PostMapping(path = "/api/professor/", produces = "application/json")
	public Professor createProfessor(@RequestBody Professor professor) {
		Professor p = new Professor();
		
		p.setName(professor.getName());
		p.setEmail(professor.getEmail());
		p.setModul(professor.getModul());
		
		professorRepository.save(p);
		return p;
	}

}
