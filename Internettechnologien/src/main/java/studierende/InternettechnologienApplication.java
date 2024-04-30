package studierende;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class InternettechnologienApplication {
	
	@Autowired
	private StudierendenRepository studierendenRepository;

	public static void main(String[] args) {
		SpringApplication.run(InternettechnologienApplication.class, args);
	}
	
	@PostConstruct
	public void createTestData() {
		Student s = new Student();
		s.setMatrikelnr(123);
		s.setName("Furkan Aydin");
		s.setEmail("furkan.aydin@students.fhnw.ch");
		s.setStudienrichtung("Wirtschaftsinformatik");
		s.setStandort("Olten");
		s.setDeleted(false);
		
		studierendenRepository.saveStudent(s);
	}

}
