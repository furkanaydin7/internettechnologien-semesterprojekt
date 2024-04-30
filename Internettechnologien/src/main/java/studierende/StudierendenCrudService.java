package studierende;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudierendenCrudService {
	
	@Autowired
	private StudierendenRepository studierendenRepository;
	
	@GetMapping(path = "/api/student/{id}", produces = "application/json")
	public Student getStudent(@PathVariable int matrikelnr) {
		return studierendenRepository.getStudentByMatrikelnr(matrikelnr);
	}
	
	@DeleteMapping(path = "/api/student/{id}", produces = "application/json")
	public boolean deleteStudent(@PathVariable int matrikelnr) {
		Student s = studierendenRepository.getStudentByMatrikelnr(matrikelnr);
		if (s == null) {
			return false;
		}
		s.setDeleted(true);
		studierendenRepository.saveStudent(s);
		return true;
	}
	
	@PutMapping(path = "/api/student/{id}", produces = "application/json")
	public boolean updateStudent(@PathVariable int matrikelnr, @RequestBody Student student) {
		Student s = studierendenRepository.getStudentByMatrikelnr(matrikelnr);
		if (s == null) {
			return false;
		}
		s.setName(student.getName());
		s.setEmail(student.getEmail());
		s.setStudienrichtung(student.getStudienrichtung());
		s.setStandort(student.getStandort());
		
		studierendenRepository.saveStudent(s);
		return true;
	}
	
	@PostMapping(path = "/api/student/", produces = "application/json")
	public Student createStudent(@RequestBody Student student) {
		Student s = new Student();
		
		s.setMatrikelnr(123456);
		s.setName(student.getName());
		s.setEmail(student.getEmail());
		s.setStudienrichtung(student.getStudienrichtung());
		s.setStandort(student.getStandort());
		s.setDeleted(false);
		
		studierendenRepository.saveStudent(s);
		return s;
	}

}
